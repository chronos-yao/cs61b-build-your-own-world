# Project 3 Prep

**For tessellating hexagons, one of the hardest parts is figuring out where to place each hexagon/how to easily place hexagons on screen in an algorithmic way.
After looking at your own implementation, consider the implementation provided near the end of the lab.
How did your implementation differ from the given one? What lessons can be learned from it?**

Answer: My implementation is actually pretty similar to the staff solution. We 
both break down the problem into steps of helper methods, such as adding 
a single Hex, adding a column of Hex and eventually the whole diagram.
I find the creation of Position class very helpful because it's a bit of messy in 
my code to do the iteration of coordinates.

-----

**Can you think of an analogy between the process of tessellating hexagons and randomly generating a world using rooms and hallways?
What is the hexagon and what is the tesselation on the Project 3 side?**

Answer: Hexagon is a single room and tesselation is the whole world. We
are going to generate random rooms and link them together with hallways.

-----
**If you were to start working on world generation, what kind of method would you think of writing first? 
Think back to the lab and the process used to eventually get to tessellating hexagons.**

Answer: probably the generation of a single random room.

-----
**What distinguishes a hallway from a room? How are they similar?**

Answer: Hallway is a room with the floor of width 1.
