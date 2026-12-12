# CS499
# Oscar Martinez
# Artifact Two: ABCU tests
# These tests check that the course loader works the way it should.
##########################################

import unittest
from io import StringIO
from contextlib import redirect_stdout
from artifact_two import load_courses, search_list, search_map, print_course


class TestABCU(unittest.TestCase):

    def setUp(self):
        # this runs before every test so every test gets the same data
        self.courses, self.course_map = load_courses("courses.csv")

    def test_load_courses(self):
        # check that there are 22 courses in the CSV file
        self.assertEqual(len(self.courses), 22)
        self.assertEqual(len(self.course_map), 22)

    def test_list_search(self):
        # search the list for CS218, make sure the list can search
        course = search_list(self.courses, "CS218")
        self.assertEqual(course["title"], "Data Structure and Algorithms")

    def test_dictionary_search(self):
        # search the dictionary for CS218, make sure the dictionary search works
        course = search_map(self.course_map, "CS218")
        self.assertEqual(course["title"], "Data Structure and Algorithms")

    def test_compare_searches(self):
        # both searches should give back the same course
        for course in self.courses:
            number = course["number"]
            list_result = search_list(self.courses, number)
            map_result = search_map(self.course_map, number)
            self.assertEqual(list_result, map_result)

    def test_missing_course(self):
        # CS999 is not a real course so both searches should return None
        self.assertIsNone(search_list(self.courses, "CS999"))
        self.assertIsNone(search_map(self.course_map, "CS999"))

    def test_prerequisites(self):
        # CS218 needs CS210 and MAT230, check pre-reqs
        course = search_map(self.course_map, "CS218")
        self.assertEqual(course["prereqs"], ["CS210", "MAT230"])

        # CS110 doesn't need anything, check pre-reqs
        course = search_map(self.course_map, "CS110")
        self.assertEqual(course["prereqs"], [])

        # every prereq should be a course in the file
        for course in self.courses:
            for prereq in course["prereqs"]:
                self.assertIn(prereq, self.course_map)

    def test_print_course(self):
        # save what gets printed for CS218
        output = StringIO()
        with redirect_stdout(output):
            print_course(self.course_map["CS218"])

        # check that the pre-reqs show up
        self.assertIn("Prerequisites: CS210, MAT230", output.getvalue())


# runs all the tests
if __name__ == "__main__":
    unittest.main()
