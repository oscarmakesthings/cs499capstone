---
layout: default
title: Computer Science Capstone ePortfolio
---

[Self-Assessment](#self-assessment) · [Inventory](#inventory) · [ABCU](#abcu) · [National Parks](#national-parks) · [Code Review](#code-review)

## Professional Self-Assessment
{: #self-assessment}

Prior to studying at Southern New Hampshire University, I attended a coding bootcamp and local community colleges. The coding bootcamp specialized in front-end web development, giving me a look into how the web works and how to build it. I originally became interested in Computer Science because I was fascinated by the ability to create anything you could imagine with code. Coming from a design background, building front end experiences was something that felt natural to me. I became more drawn to the systems side of computer science, the harder technical parts, which is why I decided to pursue my degree. I began with taking classes part-time, building up my technical expertise, before jumping full-time into SNHU. As an adult student, I worked full time the whole time I was at SNHU, even travelling abroad for medical reasons while continuing to study from there. The experience has been nothing short of fantastic and I’ve grown so much as a developer and a professional since I started.

The courses I’ve taken at SNHU have allowed me to dive into many different aspects of computer science and become a well-rounded software developer. I built projects in C++, Java, Python, JavaScript, Swift, and a few JavaScript frameworks. I also practiced by building personal projects in Go and Rust. I was able to strengthen my engineering and problem solving skills with classes such as Physics, Linear Algebra, and Discrete Math. I also earned the IBM Full Stack Software Developer certificate, which gave me hands-on experience using modern development technologies (such as React, Git, Django, Docker and Kubernetes).

During my education, I learned strong computer science fundamentals in areas like algorithms and data structures, software security, software testing and quality assurance, databases, and technical problem solving. In my CS300 class Data Structures and Algorithms Analysis and Design, I was able to focus on not just making my code functional but efficient. In real world environments, a developer can work with enormous data sets. This makes the efficiency of the code handling that data especially important. I analyzed the different run times of various algorithms under different circumstances. CS320 and CS305 (Software Testing, Automation, and QA, and Software Security respectively), taught me professional level development techniques. I learned the importance of testing your code, and automating those tests. I also learned about security risks and how sensitive information is stored in software.

I have also developed soft skills that are valuable in the workplace, such as presenting my work, written communication, collaborating with others, incorporating feedback, and communicating technical ideas to a non-technical audience. I think these skills are also important as a developer, so that the code you write and systems you build can create real business value. In my IBM Full Stack Developer Certificate, I was tasked with doing peer reviews for projects. This gave me experience giving feedback and receiving feedback from peers. In CS250, I also learned about the software development lifecycle, along with all of the roles and teamwork that goes into making a software project successful. In CS370 (Emerging Trends in CS), I wrote a white paper about developing an AI app for users with chronic illness. It was written for a non-technical audience.

Most importantly, I’ve become confident in my ability to pick up new technologies. One of the most important things I’ve learned is that a developer shouldn’t be limited by what they currently know, but empowered by their ability to learn. Knowing how to pick up a new language, framework, or other technology is an important part of the job and a developer shouldn’t shy away from the challenge. My CS465 Full Stack Development class gave me an opportunity to do just that. I built a full stack travel website using technologies such as Angular, Express, Node.js and MongoDB. Coming from a front-end development background, I really enjoyed getting more hands-on experience building the backend of an application.

For my ePortfolio, I chose three projects from my computer science education that I wanted to improve on. For software design and engineering, I chose an Android inventory app I made for CS360 (Mobile Architecture & Programming). I had taken an iOS programming course in community college and learned a lot from the experience. I rebuilt the app for iOS using Xcode, Swift, SwiftUI and SwiftData. I wanted to get more experience with iOS development as mobile development is an area of computer science that interests me. For algorithms and data structures, I chose my Pseudocode and Runtime Analysis project from CS300. I wanted to take what I had learned in that class and apply it to real code. I built a working app in Python, compared the efficiency of different data structures and algorithms, and wrote automated tests. For Databases, I chose a National Parks database app that I had first built using Java and MySQL at community college. I rebuilt the app in Python, expanded the database, improved input validation and the way records are added to the database, and I also added automated testing. I chose these three artifacts because together I think they show I’m able to build software, write efficient code in a professional manner, work with databases, and take into consideration things like security and testing while developing. Looking at my old code gave me an opportunity to appreciate how much I've grown as a developer.

Moving forward in my career, I’m becoming increasingly drawn to the more technical aspects of computer science and even engineering. I’m considering pursuing a master’s degree to further my technical education. I’m particularly interested in software engineering and where it meets the physical world. I’m excited seeing the changes and advancements in the field. Completing my degree as a first generation graduate is something I'm very proud of. I look forward to continuing to learn and grow as a software engineer over the course of my career.

[Download the professional self-assessment (Word)](materials/self-assessment/Professional%20Self%20Assesment%2C%20CS499%2C%20Oscar%20Martinez.docx)

### Capstone artifacts and code review

- [Inventory App (Software Design and Engineering)](#inventory)
- [ABCU Course Loader (Algorithms and Data Structures)](#abcu)
- [National Parks (Databases)](#national-parks)
- [Code Review](#code-review)

## Inventory App: Software Design and Engineering
{: #inventory}

**Tech stack:** Android: Java and SQLite. iOS: Swift, SwiftUI, and SwiftData.

![Inventory screen showing Notebook with 12 units in stock](materials/inventory/inventory-demo.png){: width="280"}

The artifact chosen for this milestone is an Inventory Tracking app built in Java for my CS360 class here at SNHU. The app has a simple purpose: to keep track of inventory. Users can create an account, log in, and add items with a quantity attached to them. The items can then be edited or deleted. If an item reaches a specified quantity, it's classified as low in stock and the app sends the user an SMS notification if notifications are enabled. For this enhancement, I rebuilt the Android application in Swift using SwiftUI.

<details markdown="1">
<summary aria-label="Read more about the Inventory artifact">Read more</summary>

The purpose of translating this app was to help me learn different mobile app building strategies. I previously took an iOS development class at a local community college so I went in with some experience. For the enhancement, I rewrote the app in Swift and created a new interface using SwiftUI. The interface is cleaner and simpler. This build gave me experience working with a different language while using what I already knew about building mobile apps. I planned to meet course outcomes 3 and 4. They focus on designing software solutions and using programming tools and techniques. I think I met both outcomes by rebuilding my Android app for iOS. I had to learn how Swift and SwiftUI work for this particular use case and figure out how to recreate the features from my original app. One interesting challenge was figuring out how to rebuild the same features using SwiftUI. The idea was the same but the language and app structure is very different. I couldn't just copy my Java code into Swift. I had to learn how the same things worked in iOS and rewrite parts of the app. I had a good time working on this project because it gave me a chance to try something new and get more experience building mobile apps, which is something I’m interested in career wise.

After receiving feedback from my instructor, I went back and compared the features of my original Android app to the new iOS app. Most of the main functionality was carried over, but there were some differences in how login and low stock notifications were handled. This was an intentional choice. I made some small improvements to input validation. I also made a manual testing document to test that the main features of the app worked. This helped me better understand the importance of testing and comparing functionality when rebuilding an application for a different platform.

</details>

[Download the Inventory narrative (Word)](materials/inventory/Artifact%20One%2C%20Narrative%2C%20CS499%2C%20Oscar%20Martinez.docx)

### Source code and testing

- [Original Android project on GitHub]({{ site.github.repository_url }}/tree/HEAD/_artifacts/inventory/android)
- [Enhanced iOS project on GitHub]({{ site.github.repository_url }}/tree/HEAD/_artifacts/inventory/ios)
- [iOS manual testing checklist (18 of 18 checks passed)]({{ site.github.repository_url }}/blob/HEAD/_artifacts/inventory/ios/manual-testing.md)

## ABCU Course Loader: Algorithms and Data Structures
{: #abcu}

**Tech stack:** Python with CSV course data and unittest.

![ABCU terminal session loading the course file and looking up Computer Science Capstone.](materials/abcu/abcu-demo.png){: width="312"}

For my Algorithms and Data Structures artifact, I chose my CS300 Project One: Pseudocode and Runtime Analysis for ABCU. This project was originally done during my Data Structures and Algorithms course here at SNHU. The assignment was comparing three different data structures: a vector, hash table, and binary search tree to fit the given requirements. I created pseudocode for each one and analyzed their runtime complexity to find out which would work best. I picked this artifact because I wanted to build on what I learned in CS 300. That class was a great experience for me and I wanted to learn more as well as get more hands-on experience building algorithms in Python. My original project focused on pseudocode and analysis. I wanted to take that knowledge and apply it to actual code. For my original enhancement, I optimized three algorithm problems that I had previously solved on LeetCode.

<details markdown="1">
<summary aria-label="Read more about the ABCU artifact">Read more</summary>

After receiving feedback, I realized that I needed to apply what I had learned to my original project. I went back to my ABCU pseudocode and used it as the starting point for my Python application. This gave me a chance to apply different data structures and algorithms to an actual app. I was able to keep the original requirements while improving how courses are searched for and how prerequisites are checked. The program loads courses from a CSV file, prints the courses in order, and lets the user search for a course and see its prerequisites. I also built a unit test file, to build upon what I learned in my Software QA and Testing course. All seven course loader tests passed.

A challenge I had was figuring out which data structures to use in my Python app. In my original project, I recommended using a binary search tree. For this enhancement, I decided to use a dictionary. It was simpler to work with in Python and it also gave me an efficient way to search for courses. I also kept the linear search function in my code (even if it’s not used) so I could compare the two and test that they returned the same results. Something I learned was that the data structure you choose can make a big difference. Once the courses are loaded, I can look one up by its number without scanning the whole list. That takes O(1) time on average. I also learned how using a set could make checking prerequisites more efficient. Both of these data structures make searching through the data way faster.

I enjoyed going back to this project and taking something I had written pseudocode for and turning it into a working app. This enhancement gives me the course outcomes I picked in Module One. For Outcome 2, I documented my work by making a runtime analysis chart showing the differences between the solutions. I was able to show how picking the right algorithm or data structure can make performance a lot better.

</details>

### Runtime analysis

| Problem | Algorithm | Average Time | Extra Space |
| --- | --- | --- | --- |
| Course Search | Linear Search (List) | O(n) | O(1) |
| Course Search (optimized) | Hash Map (Dictionary) | O(1) average | O(n) |
| Prerequisite Validation | Linear Search (List) | O(n) | O(1) |
| Prerequisite Validation (optimized) | Set | O(1) average | O(n) |
| Course Sorting | List Sorting | O(n log n) | O(n) |

[Download the ABCU narrative (Word)](materials/abcu/Artifact%20Two%2C%20Narrative%2C%20CS499%2C%20Oscar%20Martinez.docx)

### Source code and runtime analysis

- [Original pseudocode and analysis on GitHub (Word)]({{ site.github.repository_url }}/blob/HEAD/materials/abcu/Artifact%20Two%2C%20Original%2C%20CS499%2C%20Oscar%20Martinez.docx)
- [Enhanced Python source on GitHub]({{ site.github.repository_url }}/blob/HEAD/_artifacts/abcu/python/artifact_two.py)
- [Enhanced runtime analysis (Word)](materials/abcu/Artifact%20Two%2C%20Runtime%20Analysis%2C%20Oscar%20Martinez%2C%20CS499.docx)
- [ABCU course loader tests (7 passed)]({{ site.github.repository_url }}/blob/HEAD/_artifacts/abcu/python/test.py)
- [Course data (CSV)]({{ site.github.repository_url }}/blob/HEAD/_artifacts/abcu/python/courses.csv)

## National Parks: Databases
{: #national-parks}

**Tech stack:** MySQL with Java and JDBC in the original app, and Python and MySQL Connector/Python in the enhanced version.

![National Parks terminal session listing Crater Lake, Grand Teton, and Jasper from the sample visit records.](materials/national-parks/national-parks-demo.png){: width="364"}

For my Database artifact, I chose my final project for CIS363 Enterprise Database Systems at San Mateo Community College before I transferred to SNHU. This class counts as my CS231 Database Systems class. The original project was to build a CLI app in Java that connected to a database in MySQL. I built a National Parks database with information about the parks and had the Java command line app ask the user questions about what information they wanted to see. A user could also log information about trips and look up information about wildlife. The data was pre-filled with information from trips my wife and I took to national parks. It taught me a lot and I wanted to improve on the project.

<details markdown="1">
<summary aria-label="Read more about the National Parks artifact">Read more</summary>

For the enhancement, I translated the app to a Python command line app. I added a ton of improvements to the functionality of the app. For starters, I added another nine national parks to the database for a more informational search. The original app had a lot of admittedly sloppy user input handling practices. There was an instance where a user had to type out a full park name to search it. This could lead to a lot of errors if the user typed anything but the exact name in perfect string format (Yellowstone National Park vs. yellowstone, yellowstone nationalpark, YellowStone Park, etc.). I added a simple numbered list that shows parks and has the user pick a number. I added other input validation functions as well, to deal with things like emails, names, numbers, etc. Python has a much simpler syntax to deal with building this out than Java, which is one of the reasons I chose it. I also created a test file, using tactics I learned in CS320 (Software Testing, Automation, and QA).

I focused on course outcomes four (using well founded techniques to solve computing problems) and five (a security mindset) for this project. I believe the changes I made around handling user input show both of these outcomes. My original project had nearly no input validation. Users could add whatever names and emails they wanted into the database. My original code used parameterized queries, which I also used in my Python code to protect against SQL injection. I learned from my feedback that input validation works alongside parameterized queries to help with this problem. The validation I added helps make sure the data being entered into the database is valid. I also removed the hardcoded database password and made it so the program either gets it from an environment variable or asks the user for it. I think these changes show both of the course outcomes I originally picked.

I had a large hurdle revisiting this old code and trying to translate it into Python. While this codebase was fairly simple and straightforward to read and understand, I still had trouble rewiring the conceptual ideas into Python. The largest challenge for me was fixing all of the input validation. It was definitely a problem to solve whether I should validate input and keep the same program design or rewrite certain functionality into something simpler. I did that in a few places. In my Java app, I had to enter a unique ID for each visit. Now MySQL uses AUTO_INCREMENT to give each visit its own ID, even when two people save visits at the same time. I'm happy with how far this project has come since I originally built it.

</details>

[Download the National Parks narrative (Word)](materials/national-parks/Artifact%20Three%2C%20Narrative%2C%20CS499%2C%20Oscar%20Martinez.docx)

### Source code and testing

- [Original Java source on GitHub]({{ site.github.repository_url }}/blob/HEAD/_artifacts/national-parks/original/NationalParksApp.java)
- [Enhanced Python source on GitHub]({{ site.github.repository_url }}/blob/HEAD/_artifacts/national-parks/python/main.py)
- [Database schema and seed data (public copy)]({{ site.github.repository_url }}/blob/HEAD/_artifacts/national-parks/python/database/national_parks.sql)
- [National Parks input validation tests (6 passed)]({{ site.github.repository_url }}/blob/HEAD/_artifacts/national-parks/python/test_main.py)

## Code Review
{: #code-review}

<p><a href="https://youtu.be/Q76doxd7TG0"><img src="materials/code-review/inventory-review.jpg" width="360" alt="Watch the CS499 code review on YouTube: inventory code in Android Studio"></a></p>

[Watch my CS499 code review on YouTube](https://youtu.be/Q76doxd7TG0)
