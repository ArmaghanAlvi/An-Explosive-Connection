<!-- TITLE AND SHORT DESCRIPTION -->
<div align="center">
  <h1 align="center">An-Explosive-Connection</h1>
  <p>A 2-player platformer based on Fireboy and Watergirl</p>
  <img src="README_logo.png" alt="Logo" width="1300" height="600">
</div>
<!-- TABLE OF CONTENTS -->
<details>
  <summary>Table of Contents</summary>
  <ol>
    <li><a href="#project-overview">Project Overview</a></li>
    <li><a href="#features-and-classes">Features and Classes</a></li>
    <li><a href="#lessons">Lessons</a></li>
    <li><a href="#acknowledgements">Acknowledgements</a></li>
  </ol>
</details>


## Project Overview
I created this game in 2024 for one of my AP Chemistry final projects. The task was to simply create a game that incorporated something chemistry related, and so this was the game I decided
to make. Its based on the web game Fireboy and Watergirl, meaning its a platformer with two characters who cannot touch obstacle's made of the other character's color. Both players must reach their designated portal before they can move to the next level. 

Instead of fire and water, the characters are O2 and CH4, which result in a combustion reaction. Additionally, as a twist that deviates from the original game, the two characters can't touch each other either. 

I only completed the first three levels when I'd planned to have 10 due to time constraints, and never got around to adding them.

### Built with
**Languages used:** Java Processing, HTML, CSS  
Note: the HTML and CSS were used to allow the use of Java Processing in the Java file, and to display the results on a canvas.


## Features, Functions, and Classes
Key Control: Uses `keyPressed()` and `keyReleased()` functions along with `switch`, `case:` to register different key imputs

Color-changing title screen: the fading, cycling colors of the background are set up in the `cycleBackground()` function, which uses the millis() function, PI, the sin() function, 
and colorMode(HSB, 2.0). This allows for the background to fade through a cycle of colors.

Level unlocking: Players must complete the previous level to move on to the next one; until then, the level remains locked. Once they've beaten it once, they can revist it

`setup()` function: this is where the display window is established, as well as where all Buttons, Platform, and Sprite objects are created

`draw()` function: this function is where the program runs, essetntially. it is a long if, elif, else statement, which uses the `scene` variable to determine which screen to display.
It uses many other functions to support these scenes and their puproses.

Intersection functions: there are various functions to check intersections between the player Sprites and various other objects, like Platforms, Obstacles, BouncePads, Portals, and other Sprites

`button` class: allows the creation and manipulation of various button objects, from forward and back buttons, to tage selection buttons

`Sprite` class: allows the creation and manipulation of Sprite (player) objects. Manages things like the displying of the Sprite objects and updating of the objects' positions, which includes all of the game's physics (gravity, air resistence, friction).

`Platform` class: allows the creation and maniplation of Platform objects - these objects make up each of the different levels, and are created at the beginning, when the program starts

`Portal` class: allows the creation and maniplation of Portal objects - these objects are placed at the end of each level, and are what allow the players to complete the level

`Obstacle` class: allows the creation and manipulation of Obstacle objects - these objects serve to obstruct the players' paths

`BouncePad` class: allows the creation and manipulation of BouncePad objects - they are exactly as they sound; they allow the player sprites a jump boost of varying amounts


## Lessons
This project taught me how to repurpose an old project into something that was similar in some ways, but also completely different. 
I used my code for Super Smash Ball as a base, and repurposed it to be a 2 player team platformer game with levels rather than a ball smash battle game.
The main things I reused were the classes for buttons, sprites, and platforms, but there were many new things I had to add, like obstacles, portals, scene pathing, win conditions, etc.


## Acknowledgements
This project was made on replit.com. 


