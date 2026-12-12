//
//  ContentView.swift
//  CS499, Artifact One, Inventory App
//
//  Created by Oscar Martinez on 11/9/26.

//important imports
import Foundation
import SwiftData
import SwiftUI

//main part of program
struct ContentView: View {
    // use SwiftData to save and delete items
    @Environment(\.modelContext) private var modelContext
    
    @Query(sort: \Item.name) private var items: [Item]

    // save the alert settings
    @AppStorage("lowStockAlertsEnabled") private var alertsEnabled = false
    @AppStorage("lowStockThreshold") private var lowStockLimit = 5

    // store the text from the form
    @State private var nameText = ""
    @State private var quantityText = ""
    // a nil value makes the form active
    @State private var editingItem: Item?

    @State private var showAlert = false
    @State private var alertMessage = ""

    var body: some View {
        NavigationStack {
            List {
                Section("Item Details") {
                    TextField("Item name", text: $nameText)

                    TextField("Quantity", text: $quantityText)
                        .keyboardType(.numberPad)

                    // show Save Changes when the user edits an item
                    Button(editingItem == nil ? "Add Item" : "Save Changes") {
                        saveItem()
                    }

                    // clear the form when the user cancels the action
                    if editingItem != nil {
                        Button("Cancel Edit") {
                            clearForm()
                        }
                    }
                }

                Section("Stock") {
                    if items.isEmpty {
                        Text("Nothing in stock.")
                    }

                    ForEach(items) { item in
                        // select an item to edit it
                        Button("\(item.name): \(item.quantity) in stock") {
                            editingItem = item
                            nameText = item.name
                            quantityText = String(item.quantity)
                        }
                        .swipeActions {
                            Button("Delete", role: .destructive) {
                                deleteItem(item)
                            }
                        }
                    }
                }
            }
            .navigationTitle("Inventory")
            // open the low-stock alert settings
            .toolbar {
                NavigationLink("Settings") {
                    Form {
                        Toggle("Low-stock alerts", isOn: $alertsEnabled)
                        Stepper("Low-stock limit: \(lowStockLimit)", value: $lowStockLimit, in: 0...Int.max)
                    }
                    .navigationTitle("Settings")
                }
            }
            .alert("Inventory", isPresented: $showAlert) {
                Button("OK", role: .cancel) {}
            } message: {
                Text(alertMessage)
            }
        }
    }

    private func saveItem() {
        // store item name and amount in stock, with white spaces trimmed
        let itemName = nameText.trimmingCharacters(in: .whitespacesAndNewlines)
        let amountText = quantityText.trimmingCharacters(in: .whitespacesAndNewlines)

        // change the quantity to an integer and check the name and quantity
        guard !itemName.isEmpty, let quantity = Int(amountText), quantity >= 0 else {
            showMessage("Enter an item name and a number greater than or equal to 0.")
            return
        }

        if let item = editingItem {
            item.name = itemName
            item.quantity = quantity
        } else {
            let newItem = Item(name: itemName, quantity: quantity)
            modelContext.insert(newItem)
        }

        do {
            try modelContext.save()
        } catch {
            modelContext.rollback()
            showMessage("Item couldn't be saved.")
            return
        }

        clearForm()


        if alertsEnabled && quantity <= lowStockLimit {
            showMessage("Low stock: \(itemName) has \(quantity) in stock.")
        }
    }

    private func deleteItem(_ item: Item) {
        // Check if the user selected this item for editing
        let wasEditingItem = editingItem?.persistentModelID == item.persistentModelID
        modelContext.delete(item)

        do {
            try modelContext.save()

            if wasEditingItem {
                clearForm()
            }
        } catch {
            modelContext.rollback()
            showMessage("Item couldn't be deleted.")
        }
    }

    private func clearForm() {
        // reset the form to add another item
        nameText = ""
        quantityText = ""
        editingItem = nil
    }

    private func showMessage(_ text: String) {
        alertMessage = text
        showAlert = true
    }
}

#Preview {
    LoginPreview()
        .modelContainer(for: Item.self, inMemory: true)
}

private struct LoginPreview: View {
    // show the login screen first
    @State private var isLoggedIn = false

    var body: some View {
        if isLoggedIn {
            ContentView()
        } else {
            LoginView(isLoggedIn: $isLoggedIn)
        }
    }
}
