# CS 499
# Oscar Martinez
# Artifact Two: ABCU course advisor enhancement
# Algorithms and Data Structures
##################################################


# reads the csv file and puts the courses in a list and a dictionary
def load_courses(filename):
    courses = []      # all the courses
    course_map = {}   # course number is the key

    file = open(filename, "r")

    for line in file:
        # split the line at each comma
        parts = line.strip().split(",")

        # skip the line if it doesn't have a number and a title
        if len(parts) < 2:
            continue

        number = parts[0].strip().upper()
        title = parts[1].strip()

        # anything after the title is a prereq
        prereqs = []
        for i in range(2, len(parts)):
            prereq = parts[i].strip().upper()
            # skip it if it's blank (like from a comma at the end of the line)
            if prereq != "":
                prereqs.append(prereq)

        # I save each course as a dictionary
        course = {"number": number, "title": title, "prereqs": prereqs}

        # add it to the list and the dictionary
        courses.append(course)
        course_map[number] = course

    file.close()

    # I used a set to check that every prereq is a real course
    numbers = set(course_map.keys())
    for course in courses:
        for prereq in course["prereqs"]:
            if prereq not in numbers:
                print("Missing prerequisite", prereq)

    return courses, course_map


# list search, checks every course one by one
def search_list(courses, number):
    for course in courses:
        if course["number"] == number:
            return course
    return None


# dictionary search, jumps to the course
def search_map(course_map, number):
    if number in course_map:
        return course_map[number]
    return None


# prints all courses (sorted by course number)
def print_courses(course_map):
    for number in sorted(course_map):
        course = course_map[number]
        print(course["number"], "-", course["title"])


# prints one course and its prereqs
def print_course(course):
    if course is None:
        print("Course not found.")
        return

    print(course["number"], "-", course["title"])

    if len(course["prereqs"]) > 0:
        print("Prerequisites:", ", ".join(course["prereqs"]))
    else:
        print("Prerequisites: None")


def main():
    courses = []
    course_map = {}

    # keep showing the menu until the user picks 9
    while True:
        print()
        print("1. Load Data Structure")
        print("2. Print Course List")
        print("3. Print Course")
        print("9. Exit")
        choice = input("Enter choice: ")

        if choice == "1":
            try:
                courses, course_map = load_courses("courses.csv")
                print("Loaded", len(courses), "courses.")
            except FileNotFoundError:
                print("Can't find courses.csv")

        elif choice == "2":
            if len(courses) == 0:
                print("Load courses first.")
            else:
                print_courses(course_map)

        elif choice == "3":
            if len(courses) == 0:
                print("Load courses first.")
            else:
                number = input("Enter course number: ").strip().upper()
                course = search_map(course_map, number)
                print_course(course)

        elif choice == "9":
            print("Closing program.")
            break

        else:
            print("Invalid choice.")

# run the program
if __name__ == "__main__":
    main()
