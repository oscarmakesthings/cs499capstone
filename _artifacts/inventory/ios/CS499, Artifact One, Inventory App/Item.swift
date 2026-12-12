//
//  Item.swift
//  CS499, Artifact One, Inventory App
//
//  Created by Oscar Martinez on 11/10/26.
//

import Foundation
import SwiftData

@Model
final class Item {
    var name: String
    var quantity: Int
    
    init(name: String, quantity: Int ){
        self.name = name
        self.quantity = quantity
    }
}
