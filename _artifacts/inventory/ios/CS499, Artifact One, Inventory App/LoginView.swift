//
//  LoginView.swift
//  CS499, Artifact One, Inventory App
//
//  Created by Oscar Martinez on 11/11/26.
//

import SwiftUI

struct LoginView: View {
    @Binding var isLoggedIn: Bool

    @State private var username = ""
    @State private var password = ""
    @State private var showError = false

    var body: some View {
        NavigationStack {
            Form {
                TextField("Username", text: $username)
                    .textInputAutocapitalization(.never)
                    .autocorrectionDisabled()

                SecureField("Password", text: $password)

                Button("Log In") {
                    if username == "demo" && password == "inventory" {
                        isLoggedIn = true
                    } else {
                        showError = true
                    }
                }
            }
            .navigationTitle("Inventory Login")
            .alert("Incorrect username or password", isPresented: $showError) {
                Button("OK", role: .cancel) {}
            }
        }
    }
}
