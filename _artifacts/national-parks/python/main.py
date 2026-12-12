# National Parks Database Project
# Oscar Martinez
# CS499
#################################

import os
import getpass
import datetime
import mysql.connector

# connects to mysql
def connect_to_database():
    # password comes from NP_DB_PASSWORD so it's not in the code anymore
    # if that's not set it just asks you for it
    password = os.environ.get("NP_DB_PASSWORD")
    if password == None:
        password = getpass.getpass("mysql password: ")

    conn = mysql.connector.connect(host="localhost", user="root", password=password, database="NationalParks")
    return conn

# checks if the email is valid
def is_valid_email(email):
    # can't have spaces
    if " " in email:
        return False

    # can only have one @
    if email.count("@") != 1:
        return False

    # get the characters before and after the @
    at_spot = email.find("@")
    before = email[:at_spot]
    after = email[at_spot + 1:]

    # can't be empty before the @
    if before == "":
        return False

    # needs a dot after the @ like .com
    if "." not in after:
        return False

    return True

# checks if a name only has letters, spaces, - ' and .
# so names like Oscar Martinez-Vargas work but Oscar123 doesn't
def is_valid_name(name):
    # needs at least one letter
    has_letter = False

    for ch in name:
        if ch.isalpha():
            has_letter = True
        elif ch == " " or ch == "-" or ch == "'" or ch == ".":
            # these are ok
            pass
        else:
            return False

    return has_letter

# checks if a price looks like 150 or 150.50
def is_valid_price(text):
    if text == "":
        return False

    # go through each character, only digits and one dot are ok
    # this also stops stuff like -5, abc, nan and inf
    dots = 0
    for ch in text:
        if ch == ".":
            dots = dots + 1
        elif not ch.isdigit():
            return False

    if dots > 1:
        return False

    # just a dot by itself isn't a price
    if text == ".":
        return False

    return True

# asks for text until the user actually types something
def ask_text(question):
    while True:
        answer = input(question).strip()

        if answer == "":
            print("you didn't type anything")
        elif len(answer) > 45:
            # columns in the database are 45 chars max
            print("too long, 45 characters max")
        else:
            return answer

# asks for a whole number until it's between low and high
def ask_whole_number(question, low, high):
    while True:
        answer = input(question).strip()

        # isdigit() is only true for stuff like 7 or 2024
        # letters, decimals and negative numbers don't pass
        if not answer.isdigit():
            print("type a whole number like 1, 2, 3")
        elif int(answer) < low or int(answer) > high:
            print("has to be between " + str(low) + " and " + str(high))
        else:
            return int(answer)

# asks for a price until it's a real amount under the max
def ask_price(question, highest):
    while True:
        answer = input(question).strip()

        if not is_valid_price(answer):
            print("type an amount like 150 or 150.50")
        elif float(answer) > highest:
            print("has to be " + str(highest) + " or less")
        else:
            return float(answer)

# shows all the parks with numbers and the user picks one
# this way nobody has to type the park name and spell it right
# gives back the park name, or None if there aren't any parks
def ask_park(conn):
    cursor = conn.cursor()
    cursor.execute("SELECT parkName FROM NationalParks ORDER BY parkName")
    rows = cursor.fetchall()
    cursor.close()

    if len(rows) == 0:
        print("there aren't any parks in the database")
        return None

    # print the parks as 1. 2. 3. etc
    number = 1
    for row in rows:
        print(" " + str(number) + ". " + row[0])
        number = number + 1

    choice = ask_whole_number("pick a park: ", 1, len(rows))

    # lists start at 0 so subtract 1
    picked_row = rows[choice - 1]
    return picked_row[0]

# option 1 - add a visitor
def add_new_visitor(conn):
    print()
    print("add a visitor")

    # ask again if the name has numbers or weird symbols
    name = ask_text("visitor's full name: ")
    while not is_valid_name(name):
        print("names can only have letters, spaces, - ' and .")
        name = ask_text("visitor's full name: ")

    # ask again if the email is wrong
    email = ask_text("visitor's email: ").lower()
    while not is_valid_email(email):
        print("that email doesn't look right, it should be like name@example.com")
        email = ask_text("visitor's email: ").lower()

    # check if someone already used this email
    cursor = conn.cursor()
    cursor.execute("SELECT visitorID FROM Visitor WHERE email = %s", [email])
    row = cursor.fetchone()
    cursor.close()

    if row != None:
        print("someone already has that email")
        return

    # add the visitor, parks visited starts at 0
    cursor = conn.cursor()
    sql = "INSERT INTO Visitor (visitorName, email, totalParksVisited) VALUES (%s, %s, %s)"
    cursor.execute(sql, [name, email, 0])

    # get the id that mysql created
    new_id = cursor.lastrowid
    conn.commit()
    cursor.close()
    print("visitor added, their id is " + str(new_id))

# option 2 - places to stay that fit the budget
def check_budget(conn):
    print()
    print("places to stay")
    budget = ask_price("max budget per night? $", 100000)

    cursor = conn.cursor()
    sql = "SELECT accommodationsName, price FROM Accommodations WHERE price <= %s ORDER BY price"
    cursor.execute(sql, [budget])
    rows = cursor.fetchall()
    cursor.close()

    if len(rows) == 0:
        print("nothing in your budget")
        return

    print("places in your budget:")
    for row in rows:
        # row[0] = name, row[1] = price
        print(":", row[0], " - $" + format(row[1], ".2f"))

# option 3 - record a visit
def record_new_visit(conn):
    print()
    print("record a visit")
    park = ask_park(conn)
    if park == None:
        return

    # yellowstone opened in 1872 so nothing before that, and no future years
    this_year = datetime.date.today().year
    year = ask_whole_number("year visited: ", 1872, this_year)

    # add the visit
    cursor = conn.cursor()
    sql = "INSERT INTO Visits (parkName, yearVisited) VALUES (%s, %s)"
    cursor.execute(sql, [park, year])

    # get the id that mysql created
    new_id = cursor.lastrowid
    conn.commit()
    cursor.close()
    print("visit saved, the visit id is " + str(new_id))

# option 4 - wildlife in a park
def show_wildlife(conn):
    print()
    print("wildlife")
    park = ask_park(conn)
    if park == None:
        return

    cursor = conn.cursor()
    sql = "SELECT wildlifeName, species FROM Wildlife WHERE parkOfLocation = %s ORDER BY wildlifeName"
    cursor.execute(sql, [park])
    rows = cursor.fetchall()
    cursor.close()

    if len(rows) == 0:
        print("there's no wildlife saved for " + park)
        return

    print("wildlife in " + park + ":")
    for row in rows:
        # row[0] = animal, row[1] = species
        print("- " + row[0] + " (" + row[1] + ")")

# option 5 - entry fee for a park
def check_entry_fee(conn):
    print()
    print("entry fee")
    park = ask_park(conn)
    if park == None:
        return

    cursor = conn.cursor()
    cursor.execute("SELECT entryFee FROM NationalParks WHERE parkName = %s", [park])
    row = cursor.fetchone()
    cursor.close()

    fee = row[0]

    if fee == 0:
        print(park + " is free")
    else:
        print(park + " costs $" + format(fee, ".2f") + " to get in")

# option 6 - most visited parks
def show_most_visited(conn):
    print()
    print("most visited parks")
    how_many = ask_whole_number("how many parks do you want to see? ", 1, 50)

    # count visits per park, most visits first
    cursor = conn.cursor()
    sql = "SELECT parkName, COUNT(*) FROM Visits GROUP BY parkName ORDER BY COUNT(*) DESC LIMIT %s"
    cursor.execute(sql, [how_many])
    rows = cursor.fetchall()
    cursor.close()

    if len(rows) == 0:
        print("there aren't any visits yet")
        return

    # print them as 1. 2. 3. etc
    place = 1
    for row in rows:
        print(str(place) + ". " + row[0] + " - " + str(row[1]) + " visits")
        place = place + 1

# main menu, keeps going until you pick 7
def main():
    # connect first
    try:
        conn = connect_to_database()
    except mysql.connector.Error as e:
        print("couldn't connect to the database:", e)
        return

    running = True
    while running:
        # menu
        print()
        print("national parks database")
        print(" 1. add a visitor")
        print(" 2. find places to stay in your budget")
        print(" 3. record a visit")
        print(" 4. wildlife in a park")
        print(" 5. entry fee for a park")
        print(" 6. most visited parks")
        print(" 7. quit")
        choice = input("pick 1-7: ").strip()

        # run whatever option they picked
        try:
            if choice == "1":
                add_new_visitor(conn)
            elif choice == "2":
                check_budget(conn)
            elif choice == "3":
                record_new_visit(conn)
            elif choice == "4":
                show_wildlife(conn)
            elif choice == "5":
                check_entry_fee(conn)
            elif choice == "6":
                show_most_visited(conn)
            elif choice == "7":
                print("bye")
                running = False
            else:
                print("that's not an option, pick 1-7")
        except mysql.connector.Error as e:
            # if mysql gives an error undo it and go back to the menu
            conn.rollback()
            print("database error:", e)

    # close connection when done
    conn.close()

# so main() doesn't run when the tests import this file
if __name__ == "__main__":
    main()