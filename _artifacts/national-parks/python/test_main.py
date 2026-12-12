# Tests for the input checks in main.py
#######################################

import unittest
from main import is_valid_email, is_valid_name, is_valid_price


class TestEmail(unittest.TestCase):

    # these should work
    def test_good_emails(self):
        self.assertTrue(is_valid_email("oscar@example.com"))
        self.assertTrue(is_valid_email("first.last@school.edu"))

    # these should fail
    def test_bad_emails(self):
        self.assertFalse(is_valid_email("oscar"))               # no @
        self.assertFalse(is_valid_email("oscar@"))              # nothing after @
        self.assertFalse(is_valid_email("@example.com"))      # nothing before @
        self.assertFalse(is_valid_email("oscar@example"))       # no dot
        self.assertFalse(is_valid_email("a b@example.com"))   # has a space
        self.assertFalse(is_valid_email("a@b@example.com"))   # two @


class TestName(unittest.TestCase):

    # these should work
    def test_good_names(self):
        self.assertTrue(is_valid_name("Oscar Martinez"))
        self.assertTrue(is_valid_name("Oscar Martinez-Vargas"))
        self.assertTrue(is_valid_name("O.M. Vargas"))

    # these should fail
    def test_bad_names(self):
        self.assertFalse(is_valid_name("Oscar123"))    # has numbers
        self.assertFalse(is_valid_name("Oscar!"))      # has a symbol
        self.assertFalse(is_valid_name("--- ..."))   # no letters


class TestPrice(unittest.TestCase):

    # these should work
    def test_good_prices(self):
        self.assertTrue(is_valid_price("150"))
        self.assertTrue(is_valid_price("150.50"))
        self.assertTrue(is_valid_price("0"))

    # these should fail
    def test_bad_prices(self):
        self.assertFalse(is_valid_price("abc"))      # letters
        self.assertFalse(is_valid_price("-5"))       # negative
        self.assertFalse(is_valid_price("1.2.3"))    # two dots
        self.assertFalse(is_valid_price("nan"))      # not a real number
        self.assertFalse(is_valid_price("inf"))      # not a real number
        self.assertFalse(is_valid_price(""))         # empty


if __name__ == "__main__":
    unittest.main()
