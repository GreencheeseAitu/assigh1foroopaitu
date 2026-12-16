# assigh1foroopaitu
[- - > Petri Hub assignment < - -

By Askar Danial IT-2606

I this repository made code for simulation of petri with microbes

General explanation of the code:
- - On the class "Microbe.java" you can find several varibales, from name to energyformic. Later you can find checking for correct data and general reciving data code parts. Also you may see eating function, dividing andd @override
- - On class "PetriDish.java" similliar thing with Microbe but for Petri: checking, indexes, calculating the average, most cool, removing deady crobs and printreport. Also we should notice the tick system, that one is really popular route to solve computer time on most projects (For example Minecraft)
- - On "PetriTests.java" - tests for unusual data (for example 95+20 food). I mean, that part is mostly for testing is i am making right and no mistakes
- - On "Main.java" lies main part code main simulations. So, there's microbes (including broken one). And right after 8 tick the programm ends
 
  Q&A section:
  1) We have not setters for Species and gen because that parameter cannot be changed. And Energyformic is that parameter that always changes
  2) Saving before ensures that newly microbes which are added to the end of the array starting at index before are not processed during the exact same tick in which they were born.
  3) When I first ran Main and printed a microbe object with println, the console output unreadable memory hashes like "Microbe@skibidi283818892" instead of the microbe's stats. Coming from Python and C++, I had accidentally written the method name in lowercase as "public String tostring()", and without "@Override", the compiler treated it as a brand-new method instead of replacing "Object.toString()". After looking up how Java handles string conversion, I fixed the capitalization to "toString()" and added the "@Override" annotation so the compiler catches any naming typos automatically.
 
  4) On "results' will be results //ofc
 
  How to Compile and Run:

 - Open your terminal in the project root directory and run the following commands:


 - Compile the source files
 - javac -d out src/*.java

 - Run the main simulation
 - java -cp out Main

 - Run the unit tests
 - java -cp out PetriTests
