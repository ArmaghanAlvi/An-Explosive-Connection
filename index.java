//Defining global variables 
float PIvalue;
int scene = 1;
int level = 0;
int levelsUnlocked = 1;
int playerNum = 2;
int deaths = 0;
int winRectX = 1920;
String winner;
color winColor;

int xIn = -590;
int xIn2 = 590;
int yIn = -300;
int yIn2 = 300;

int xOut = 0;
int xOut2 = 0;
int yOut = 0;
int yOut2 = 0;

boolean alive1 = true;
boolean alive2 = true;

boolean bluePortal = false;
boolean redPortal = false;

//Player controls variables
boolean left1 = false;
boolean right1 = false;
boolean up1 = false;

boolean left2 = false;
boolean right2 = false;
boolean up2 = false;

boolean left3 = false;
boolean right3 = false;
boolean up3 = false;

boolean left4 = false;
boolean right4 = false;
boolean up4 = false;

//Creating the fonts
PFont times = createFont("Times", 100, true);
PFont serif = createFont("serif", 50, true);

//Creating the Images - EDIT (POSSIBLY)
PImage titleLogo1 = loadImage("Title-Logo1.png");
PImage titleLogo2 = loadImage("Title-Logo2.png");

PImage menuImage = loadImage("menu-gear.png");

PImage keyImageA = loadImage("icons8-a-key-96.png");
PImage keyImageW = loadImage("icons8-w-key-96.png");
PImage keyImageD = loadImage("icons8-d-key-96.png");
PImage keyImageE = loadImage("icons8-e-key-96.png");

PImage keyImageLeft = loadImage("icons8-left-button-96.png");
PImage keyImageUp = loadImage("icons8-up-button-96.png");
PImage keyImageRight = loadImage("icons8-right-button-96.png");
PImage keyImageShift = loadImage("icons8-shift-96.png");

//Creating the objects - EDIT (ADDITIONS)
//Buttons
button playButton = new button();
button instructionsButton = new button();
button quitButton = new button();
button backButton1 = new button();
button backButton2 = new button();
button backButton3 = new button();

button qYes = new button();
button qNo = new button();

button level1 = new button();
button level2 = new button();
button level3 = new button();
button level4 = new button();
button level5 = new button();
button level6 = new button();
button level7 = new button();
button level8 = new button();
button level9 = new button();
button level10 = new button();

button menuGear = new button();

//Creating the Arrays
Platform [] platforms1;
Platform [] platforms2;
Platform [] platforms3;
Platform [] platforms4;
Platform [] platforms5;
Platform [] platforms6;
Platform [] platforms7;
Platform [] platforms8;
Platform [] platforms9;
Platform [] platforms10;

Portal [] portals1;
Portal [] portals2;
Portal [] portals3;

Obstacle [] obstacles2; //number is based on which level it is for
Obstacle [] obstacles3;

BouncePad [] bouncePads3; //number is based on which level it is for

Sprite [] sprites;

void setup(){
  size(1280, 600);
  frameRate(80);
  smooth(8);
  textAlign(CENTER, CENTER);
  rectMode(CENTER);
  imageMode(CENTER);

  //Setting up the platforms - EDIT (ADDITIONS))
  //Level 1
  platforms1 = new Platform[5]; //Platfrom array with 1 platforms (starts from 0)
  platforms1[0] = new Platform(0, height - 40, width, 70);
  platforms1[1] = new Platform(width * 0.8, height - 140, 130, 30);
  platforms1[2] = new Platform(width * 0.6, height - 220, 130, 30);
  platforms1[3] = new Platform(width * 0.4, height - 320, 130, 30);
  platforms1[4] = new Platform(width * 0.2, height - 420, 130, 30);
  platforms1[5] = new Platform(width * 0.4, height - 500, width * 0.8, 50);

  portals1 = new portals[1];
  portals1[0] = new Portal(1100, height - 575, "blue");
  portals1[1] = new Portal(1200, height - 575, "red");

  
  //Level 2
  platforms2 = new PLatform[11];
  platforms2[0] = new Platform(0, height - 40, width, 70);
  platforms2[1] = new Platform(width/2 - 150, height - 130, 130, 30);
  platforms2[2] = new Platform(width/2 + 330, height - 150, 130, 30);
  platforms2[3] = new Platform(width/2 + 430, height - 240, 130, 30);
  platforms2[4] = new Platform(width/2 + 330, height - 330, 130, 30);
  platforms2[5] = new Platform(width/2 + 430 , height - 420, 130, 30);
  platforms2[6] = new Platform(width/2 + 280 , height - 510, 130, 30);
  platforms2[7] = new Platform(width/2 - 80, height - 350, 180, 30);
  platforms2[8] = new Platform(width/2 - 475, height - 320, 250, 30);
  platforms2[9] = new Platform(-50, height - 410, 120, 30);
  platforms2[10] = new Platform(width/2 - 500, height - 320, 250, 30);
  platforms2[11] = new Platform(125, height - 500, 300, 30);

  obstacles2 = new Obstacle[3];
  obstacles2[0] = new Obstacle(width/2 - 250, height - 43, 400, 10, "red");
  obstacles2[1] = new Obstacle(width/2 - 152, height - 131, 135, 8, "blue");
  obstacles2[2] = new Obstacle(width/2 - 15, height - 353, 50, 8, "red");
  obstacles2[3] = new Obstacle(width/2 - 420, height - 323, 120, 8, "blue");
  
  portals2 = new Portal[1];
  portals2[0] = new Portal(200, height - 575, "blue");
  portals2[1] = new Portal(300, height - 575, "red");

  
  //Level 3
  platforms3 = new Platform[9];
  platforms3[0] = new Platform(0, height - 40, width, 70);
  platforms3[1] = new Platform(width/2 - 150, height/2 - 10, 300, 20);
  platforms3[2] = new Platform(width/2 - 300, height/2 - 110, 600, 20);
  platforms3[3] = new Platform(width/2 + 400, height - 150, 130, 30);
  platforms3[4] = new Platform(width - 90, height - 350, 180, 30);
  platforms3[5] = new Platform(width/2 + 380, height - 430, 100, 30);
  platforms3[6] = new Platform(width/2 + 100, height - 480, 100, 30);
  platforms3[7] = new Platform(width/2 - 200, height - 480, 100, 30);
  platforms3[8] = new Platform(125, height/2 - 10, 130, 30);
  platforms3[9] = new Platform(240, height - 200, 130, 30);

  obstacles3 = new Obstacle[5];
  obstacles3[0] = new Obstacle(width/2 - 160, height - 45, 140, 10, "red");
  obstacles3[1] = new Obstacle(width/2 + 20, height - 45, 140, 10, "blue");
  obstacles3[2] = new Obstacle(width/2 - 300, height/2 - 113, 300, 8, "blue");
  obstacles3[3] = new Obstacle(width/2, height/2 - 113, 300, 8, "red");
  obstacles3[4] = new Obstacle(width/2 + 99, height - 483, 103, 8, "blue");
  obstacles3[5] = new Obstacle(width/2 - 201, height - 483, 103, 8, "red");
  
  bouncePads3 = new BouncePad[1];
  bouncePads3[0] = new BouncePad(width/2 + 460, height - 155, -16);
  bouncePads3[1] = new BouncePad(300, height - 205, -13);
  
  portals3 = new Portal[1];
  portals3[0] = new Portal(width/2 - 75, height/2 - 80, "blue");
  portals3[1] = new Portal(width/2 + 25, height/2 - 80, "red");

  //Level 4
  platforms4 = new Platform[0];
  platforms4[0] = new Platform(0, height - 40, width, 70);

  //Level 5

  //Level 6

  //Level 7

  //Level 8

  //Level 9

  //Level 10
  

  

  //Setting up the players/balls - EDIT (ADDITIONS)
  sprites = new Sprite[1];
  sprites[0] = new Sprite(75, height - 100, color(100, 100, 200), "O₂", 1, "blue");
  sprites[1] = new Sprite(175, height - 100, color(200, 100, 100), "CH₄", 2, "red");
  

}

void draw(){
/*
      ---------- Scene 1: Title Screen ----------
*/
  if (scene == 1){
    cycleBackground();
    titleScreen();
  } 

/*
      ---------- Scene 2: Instructions Menu ----------
*/    
  else if(scene == 2){
    //Background and border
    background(75);
    border();

    //Title and instructions 
    instructionsText();

    //Controls
    playerControls();

    //Back button
    textSize(30);
    backButton1.create(105, 65, 160, 60, color(200, 100, 100), 1, "Back");
    backButton1.back(43, 65, 60, 48, 82);
  }

/*
      ---------- Scene 3: Quit Game screen ----------
*/    
  else if(scene == 3){
    //Exit Window
    exitWindow();

    //No
    qNo.create(width/2 + 110, height/2 + 20, 100, 50, color(200, 100, 100), 1, "No");

    //Yes
    qYes.create(width/2 - 110, height/2 + 20, 100, 50, color(100, 200, 100), 0, "Yes");
    if (scene == 0){
      background(0);
      exit();
    }

  }

/*
      ---------- Scene 4: Level Selection  ----------
*/    
  else if(scene == 4){
    //Background and border
    background(225);
    border();

    //Title
    textSize(70);
    fill(0);
    text("Level Selection", width/2, 60);

    //Levels
    levelSelect();
    
    //Back button
    textSize(30);
    backButton2.create(105, 65, 160, 60, color(200, 100, 100), 1, "Back");
    backButton2.back(43, 65, 60, 48, 82);
  } 


/*
    ---------- Scene 5: Levels + Gameplay  ----------
*/
   else if(scene == 5){
    pushStyle();
     if (ballIntersect(sprites[0], sprites[1])) {
       for (int i = 0; i < 2; i++){ sprites[i].reset(); } 
     }
    if (level == 1){
      //Level 1
      background(255);

      //Create the menu button
      menuGear.menuButton();
      
      //Displaying the portals
      for (int i = 0; i < portals1.length; i++){
        portals1[i].display();
      }

      //Checking if the players/balls are intersecting with the portals
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < portals1.length; i++){
          //If both players are touching the center of their respective portals, then send to next level
          if (portIntersect(sprites[0], portals1[0])){
            bluePortal = true;
          } else {
            bluePortal = false;
          }

          if (portIntersect(sprites[1], portals1[1])){
            redPortal = true;
          } else {
            redPortal = false;
          }

          if (bluePortal == true && redPortal == true){
            level = 2;
            levelsUnlocked = 2;
            bluePortal = false;
            redPortal = false;
            //Sprites' reset to beginning of level
            for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
            break;
          }
        }
      }

      //Displaying the platforms
      for (int i = 0; i < platforms1.length /* The length of the platforms array*/; i++) {
        platforms1[i].display(); //Displaying all platform objects in the array
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms1.length /* The length of the platforms1 array*/; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms1[i] /*Whichever platform is being checked in this instance of the loop*/)){
            sprites[spriteNum].land(platforms1[i].y, platforms1[i].h);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

    } else if(level == 2){
      //Level 2 
      background(200);

      //Create the menu button
      menuGear.menuButton();
      
      //Displaying the portals
      for (int i = 0; i < portals2.length; i++){
        portals2[i].display();
      }

      //Checking if the players/balls are intersecting with the portals
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < portals2.length; i++){
          //If both players are touching the center of their respective portals, then send to next level
          if (portIntersect(sprites[0], portals2[0])){
            bluePortal = true;
          } else {
            bluePortal = false;
          }

          if (portIntersect(sprites[1], portals2[1])){
            redPortal = true;
          } else {
            redPortal = false;
          }

          if (bluePortal == true && redPortal == true){
            level = 3;
            levelsUnlocked = 3;
            bluePortal = false;
            redPortal = false;
            //Sprites' reset to beginning of level
            for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
            break;
          }
        }
      }

      //Displaying the platfroms
      for (int i = 0; i < platforms2.length /* The length of the platforms array*/; i++) {
        platforms2[i].display(); //Displaying all platform objects in the array
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms2.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms2[i])){
            sprites[spriteNum].land(platforms2[i].y, platforms2[i].h);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

      //Displaying the obstacles
      for (int i = 0; i < obstacles2.length; i++){
        obstacles2[i].display();
      }

      //Checking if the players/balls are intersecting with the obstacles
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        //If a sprite intersects with its opposite color, then reset everyone
        for (int i = 0; i < obstacles2.length; i++){
          if (obsIntersect(sprites[0], obstacles2[i]) && obstacles2[i].type == "red"){
            for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
            break;
          } else if(obsIntersect(sprites[1], obstacles2[i]) && obstacles2[i].type ==  
                    "blue"){
            for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
            break;
          }
        }
      }
      
      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }


    } else if (level == 3){
      //Level 3
      background(200, 170, 170);

      //Create the menu button
      menuGear.menuButton();
      
      //Displaying the portals
      for (int i = 0; i < portals2.length; i++){
        portals3[i].display();
      }
      
      //Displaying all platform objects in this array
      for (int i = 0; i < platforms3.length; i++){
        platforms3[i].display();         
      }

      //Displaying the obstacles
      for (int i = 0; i < obstacles3.length; i++){
        obstacles3[i].display();
      }

      //Checking if the players/balls are intersecting with the obstacles
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < obstacles3.length; i++){
          if (obsIntersect(sprites[0], obstacles3[i]) && obstacles3[i].type == "red"){
            for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
            break;
          } else if(obsIntersect(sprites[1], obstacles3[i]) && obstacles3[i].type ==  
                    "blue"){
            for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
            break;
          }
        }
      }
      
      //Displaying the bounce pads
      for (int i = 0; i < bouncePads3.length; i++){
        bouncePads3[i].display();         
      }

      //Explaining the bounce pads
      pushStyle();
      textSize(20);
      fill(40, 120, 40)
      text("These make \nyou jump \nhigher", width/2 + 490, height - 215)
      popStyle();

      //Checking if the players/balls are intersecting with the bounce pads
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < bouncePads3.length; i++){
          if (padIntersect(sprites[spriteNum], bouncePads3[i])){
            sprites[spriteNum].bounce = true;
            sprites[spriteNum].bounceSpeed = bouncePads3[i].bounceSpeed;
            break;
          } else {
            sprites[spriteNum].bounce = false;
          }
        }
      }

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms3.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms3[i])){
            sprites[spriteNum].land(platforms3[i].y, platforms3[i].h);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

      //Checking if the players/balls are intersecting with the portals
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < portals3.length; i++){
          //If both players are touching the center of their respective portals, then send to next level
          if (portIntersect(sprites[0], portals3[0])){
            bluePortal = true;
          } else {
            bluePortal = false;
          }

          if (portIntersect(sprites[1], portals3[1])){
            redPortal = true;
          } else {
            redPortal = false;
          }

          if (bluePortal == true && redPortal == true){
            level = 4;
            levelsUnlocked = 4;
            bluePortal = false;
            redPortal = false;
            //Sprites' reset to beginning of level
            for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
            break;
          }
        }
      }

    } else if (level == 4){
      //Level 4 - EDIT (AMEND)
      background(170, 200, 170);

      //Create the menu button
      menuGear.menuButton();
      
      //Displaying all platform objects in this array
      for (int i = 0; i < platforms4.length; i++){
        platforms4[i].display(); 
      }

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms4.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms4[i])){
            sprites[spriteNum].land(platforms4[i].y, platforms4[i].h);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }

    } else if (level == 5){
      //Level 5 - EDIT (AMEND)
      background(170, 170, 200);

      //Displaying all platform objects in this array
      for (int i = 0; i < platforms5.length; i++){
        platforms5[i].display(); 
      }

      //Displaying all of the player characters
      for (int i = 0; i < playerNum; i++){
        sprites[i].update();
        sprites[i].display();
      }

      //Checking if the players/balls are intersecting with the platforms
      for (int spriteNum = 0; spriteNum < playerNum; spriteNum++){
        for (int i = 0; i < platforms5.length; i++){
          //If a player is on a platform, then have them land on it
          if (platIntersect(sprites[spriteNum], platforms5[i])){
            sprites[spriteNum].land(platforms5[i].y, platforms5[i].h);
            break;
          } else {
            //Otherwise, they aren't connected to a platform
            sprites[spriteNum].connected = false;
          }
        }
      }
    }
    deathCheck();
    if (deaths == (playerNum - 1)){
      scene = 8;
    }
    popStyle();
/*
      ---------- Scene 6: Level Failed + Restart ----------
*/
  } else if(scene == 6){
    

  } else if(scene == 7){
    pushStyle();
    rectMode(CORNER);
    noStroke();
    fill(240, 240, 240, 5)
    rect(0, 0, width, height);
    popStyle();
    menuWindow();
    
     //No
    qNo.create(width/2 + 110, height/2 + 20, 100, 50, color(200, 100, 100), 5, "No");

    //Yes
    qYes.create(width/2 - 110, height/2 + 20, 100, 50, color(100, 200, 100), 4, "Yes");
     
    if (scene == 4){
      for (int i = 0; i < playerNum; i++){ sprites[i].reset(); } 
    }
     
  }
}


/*
      ---------- Key Control Functions ----------
*/
//If a control key is pressed, it makes that control true
void keyPressed(){
  switch(keyCode){
    //Player 1
    case 65: //A
      left1 = true; 
      break;
    case 87: //W
      up1 = true;
      break;
    case 68: //D
      right1 = true;
      break;

    //Player 2
    case 37: //Left Arrow
      left2 = true;
      break;
    case 38: //Up Arrow
      up2 = true;
      break;
    case 39: //Right Arrow
      right2 = true;
      break;

    }
  if (scene == 8 && winRectX == width/2 && keyCode == 10){
    //Changing to level selection scene
    scene = 4;

    //Resetting deaths
    deaths = 0;
    alive1 = true;
    alive2 = true;

  }
}

//If a control key is released, it makes that control false (ya know, so they don't slide forever)
void keyReleased(){
  switch(keyCode){
    //Player 1
    case 65: //A
      left1 = false;
      break;
    case 87: //W
      up1 = false;
      break;
    case 68: //D
      right1 = false;
      break;

    //Player 2
    case 37: //Left Arrow
      left2 = false;
      break;
    case 38: //Up Arrow
      up2 = false;
      break;
    case 39: //Right Arrow
      right2 = false;
      break;

   }
} 



/*
        ---------- Modulizing the Code ----------
*/

//THIS IS THE STUFF THAT NEEDS A LOT OF EDITTING
//MAKE IS SO THAT A LOT OF THE GAMEPLAY IS MODULIZED - NEED TO GO BACK TO SCENE 5 AND MODULIZE IT
//THE SCENES ALSO NEED TO BE RE-ASSIGNED


void cycleBackground(){
  pushStyle();  //Makes this part its own style

  //The Color-cycle background
  PIvalue = TWO_PI * (millis()%100000)/100000.0; // over every 10000 milliseconds, the PIvalue slowly increases
  hue = sin(PIvalue); //Cycles the colors
  colorMode(HSB, 2.0);//Lets the colors be cycled by one variable
  background(hue + 1, 2, 2);

  //Border
  border();
  popStyle();   //Resets the style
}

void titleScreen(){
  //The title image - EDIT (AMEND)
  pushStyle();
  ellipseMode(CENTER);

  int platX = width/2;
  int platY = 450;

  //Platform
  stroke(255);
  fill(0);
  strokeWeight(10);
  rect(platX, platY, width*(3/5), 200, 10, 10, 150, 150);
  strokeWeight(5);
  stroke(0);

  //Ball 1 
  fill(100, 100, 200);
  ellipse(platX - 140, platY - 140, 100, 100);
  fill(0);
  textSize(50);
  text("O₂", platX - 190, platY - 200, 100, 100);

  //Ball 2 
  stroke(0);
  fill(200, 100, 100);
  ellipse(platX + 140, platY - 140, 100, 100);
  fill(0);
  textSize(40);
  text("CH₄", platX + 90, platY - 197.5, 100, 100);
  
  //The Title
  image(titleLogo1, width/2, 80, 700, 100);
  image(titleLogo2, width/2, 160, 600, 90);

  //The buttons
  //Menu Button
  textSize(24);
  instructionsButton.create(platX, platY, 140, 50, color(100, 100, 200), 2, "How to Play");

  //Quit Game Button
  textSize(26);
  quitButton.create(platX + 160, platY, 140, 50, color(200, 100, 100), 3, "Quit Game");

  //Play Button
  textSize(30);
  playButton.create(platX - 160, platY, 140, 50, color(100, 200, 100), 4, "Play");

  popStyle();
}

void instructionsText(){
  //Title
  fill(255);
  textSize(100);
  text("How to Play", width/2, 75);

  //Description
  textSize(24);
  text("Oxygen gas (O₂) and methane gas (CH₄) are the two reactants in a simple combustion reaction. \n Keep the oxygen and methane away from each other, or they will combust. \n All things composed of oxygen will be represented as blue, \n and all things composed of methane will be represented as red. \n Get each molecule to it's respective portal to move to the next level.", width/2, 222);
}

void playerControls(){ //EDIT (MOVE STUFF)
  //Player 1
  textSize(30);
  text("Player 1 (O₂)", width/3, 350);

  textSize(20);
  text("Move\nLeft", width/3 - 70, 545);
  image(keyImageA, width/3 - 70, 490, 80, 80);

  text("Jump", width/3, 385);
  image(keyImageW, width/3, 430, 80, 80);

  text("Move\nRight", width/3 + 70, 545);
  image(keyImageD, width/3 + 70, 490, 80, 80);

  //Player 2
  textSize(30);
  text("Player 2 (CH₄)", width * (2/3), 350);

  textSize(20);
  text("Move\nLeft", width * (2/3) - 70, 545);
  image(keyImageLeft, width * (2/3) - 70, 490, 80, 80);

  text("Jump", width * (2/3), 385);
  image(keyImageUp, width * (2/3), 430, 80, 80);

  text("Move\nRight", width * (2/3) + 70, 545);
  image(keyImageRight, width * (2/3) + 70, 490, 80, 80);

}

void exitWindow(){
  //Exit Window
  stroke(0);
  strokeWeight(15);
  fill(255);
  rect(width/2, height/2, width * (3/5), height * (2/5), 50);

  //Text
  textSize(42);
  fill(0);
  text("Are you sure you want to quit?", width/2, height/2 - 85);
}

void menuWindow(){
  //Menu Window
  stroke(0);
  strokeWeight(15);
  fill(215);
  rect(width/2, height/2, width * (3/5), height * (2/5), 50);

  //Text
  textSize(42);
  fill(0);
  text("Return to Level Selection?", width/2, height/2 - 70);
}

//Creates a level buttons screen - one button each level
void levelSelect(){
  level1.levelButton("1", width/6 - 30, height/3 + 50, 100, 100, 1);
  level2.levelButton("2", width * (2/6) - 20, height/3 + 50, 100, 100, 2);
  level3.levelButton("3", width * (3/6), height/3 + 50, 100, 100, 3);
  level4.levelButton("4", width * (4/6) + 20, height/3 + 50, 100, 100, 4);
  level5.levelButton("5", width* (5/6) + 30, height/3 + 50, 100, 100, 5);
  level6.levelButton("6", width/6 - 30, height * (2/3) + 50, 100, 100, 6);
  level7.levelButton("7", width * (2/6) - 20, height * (2/3) + 50, 100, 100,7);
  level8.levelButton("8", width * (3/6), height * (2/3) + 50, 100, 100,8);
  level9.levelButton("9", width * (4/6) + 20, height * (2/3) + 50, 100, 100,9);
  level10.levelButton("10", width* (5/6) + 30, height * (2/3) + 50, 100, 100, 10);
}

void borderCheck(){
  for (int i = 0; i < sprites.length; i++){
    if (sprites[i].x <= 5){
      sprites[i].speedX = 0;
      
    } else if (sprites[i].x >= width - 5){
      sprites[i].speedX = 0;
    }
  }
}

/*
          -----Other Functions-----
*/
//Sets the black border around the non-level screens
void border(){
  noFill();
  stroke(0);
  strokeWeight(20);
  rect(width/2, height/2, width, height);
}

//Checks if the platform is intersecting with the sprite
boolean platIntersect(Sprite r1, Platfrom r2){
  float distanceX = (r1.x + r1.w/2) - (r2.x + r2.w/2);
  float distanceY = (r1.y + r1.h/2) - (r2.y + r2.h/2);
  //You can use dot notation to acess a variable of a specific option; ex. object.xPos
  float combinedHalfW = r1.w/2 + r2.w/2;
  float combinedHalfH = r1.h/2 + r2.h/2;

  //Check for intersection on the x-axis
  if (abs(distanceX) < combinedHalfW){
    //Check for intersection on the y-axis
    if (abs(distanceY) < combinedHalfH){
      //They are interesecting
      return true;
    } 
  }  
}

//Checks if the sprite is intesecting the portal
boolean portIntersect(Sprite r1, Portal r2){
  float distanceX = (r1.x + r1.w/2) - (r2.x + r2.w/2);
  float distanceY = (r1.y + r1.h/2) - (r2.y + r2.h/2);
  float combinedHalfW = r1.w/2 + r2.w/2;
  float combinedHalfH = r1.h/2 + r2.h/2;

  //Check for intersection on the x-axis
  if (abs(distanceX) < combinedHalfW - 15){
    //Check for intersection on the y-axis
    if (abs(distanceY) < combinedHalfH){
      //They are interesecting
      return true;
    } 
  }
  
}

//Checks if the sprite is intersecting the bounce pad
boolean padIntersect(Sprite r1, BouncePad r2){
  float distanceX = (r1.x + r1.w/2) - (r2.x + r2.w/2);
  float distanceY = (r1.y + r1.h/2) - (r2.y + r2.h/2);
  float combinedHalfW = r1.w/2 + r2.w/2;
  float combinedHalfH = r1.h/2 + r2.h/2;

  //Check for intersection on the x-axis
  if (abs(distanceX) < combinedHalfW - 15){
    //Check for intersection on the y-axis
    if (abs(distanceY) < combinedHalfH){
      //They are interesecting
      return true;
    } 
  }
}

//Checks if the sprite is intersecting the obstacle
boolean obsIntersect(Sprite r1, Obstacle r2){
  float distanceX = (r1.x + r1.w/2) - (r2.x + r2.w/2);
  float distanceY = (r1.y + r1.h/2) - (r2.y + r2.h/2);
  float combinedHalfW = r1.w/2 + r2.w/2;
  float combinedHalfH = r1.h/2 + r2.h/2;

  //Check for intersection on the x-axis
  if (abs(distanceX) < combinedHalfW - 15){
    //Check for intersection on the y-axis
    if (abs(distanceY) < combinedHalfH){
      //They are interesecting
      return true;
    } 
  }
}

//Checks if two balls are intersecting
boolean ballIntersect(Sprite b1, Sprite b2){
  float distanceX = (b1.x + b1.w/2) - (b2.x + b2.w/2);
  float distanceY = (b1.y + b1.h/2) - (b2.y + b2.h/2);

  float combinedHalfW = b1.w/2 + b2.w/2;
  float combinedHalfH = b1.h/2 + b2.h/2;

  //Check for intersection on the x-axis
  if (abs(distanceX) < combinedHalfW){
    //Check for intersection on the y-axis
    if (abs(distanceY) < combinedHalfH){
      //They are interesecting
      return true;
    } 
  }  
}

  
//Checks if players die - EDIT (AMEND)
void deathCheck(){
  for (int i = 0; i < playerNum; i++){
    if (sprites[i].x < -25 || sprites[i].x > 1305 || sprites[i].y > 600){
      if (i == 0 && alive1 == true){
        deaths++
        alive1 = false;
      } 
      if (i == 1 && alive2 == true){
        deaths++
        alive2 = false;
      } 
      if (i == 2 && alive3 == true){
        deaths++
        alive3 = false;
      } 
      if (i == 3 && alive4 == true){
        deaths++
        alive4 = false;
      }
    }
    //If there is only one player left, the living player the winner
    if (deaths == (playerNum - 1)){
      if (alive1){
        winner = "Player 1";
        winColor = color(225, 0, 0, 150);
      } else if (alive2){
        winner = "Player 2";
        winColor = color(0, 0, 255, 150);
      } else if (alive3){
        winner = "Player 3";
        winColor = color(0, 225, 0, 150);
      } else if (alive4){
        winner = "Player 4";
        winColor = color(225, 225, 0, 150);
      }
    }
  }
}




/*
        ---------- Creating the Classes ----------
*/
class button {
  //intialize the variables in the class
  button(){
    int x; 
    int y;
    int w;
    int h;
    int p;

    color c;

    String message;
    String t;
    String b;

    int bx;
    int by;
    int bx2;
    int by2a;
    int by2b;
  }
    //A method that sets the position, size, and color of a button, puts text over it, and lets it change the scene 
  void create(x, y, w, h, c, s, message){
    pushStyle();

    fill(c);
    strokeWeight(5);
    rect(x, y, w, h, 10);

    fill(0);
    text(message, x, y);

    if (mouseX >= x - (w/2) && mouseX <= x + (w/2) && mouseY >= y - (h/2) && mouseY <= y + (h/2)){
      fill(c, 150);
      rect(x, y, w, h, 10);
      if (mousePressed){
        scene = s;
      }
    }
    popStyle();
  }

  void back(bx, by, bx2, by2a, by2b){
    pushStyle();
    stroke(0);
    strokeWeight(5);
    noFill();
    beginShape();
    vertex(bx2, by2a);
    vertex(bx, by);
    vertex(bx2, by2b);
    endShape();
    popStyle();
  }

  void levelButton(t, x, y, w, h, levelNum){
    pushStyle();

    textAlign(CENTER, CENTER);
    textSize("50");
    fill(125);
    stroke(0);
    strokeWeight(10);
    rect(x, y, w, h);
    fill(25);
    text(t, x, y);

    if (mouseX >= x - (w/2) && mouseX <= x + (w/2) && mouseY >= y - (h/2) && mouseY <= y + (h/2)){
      fill(220, 220, 220, 150);
      rect(x, y, w, h);
      
      if (mousePressed && levelsUnlocked >= levelNum){
        level = levelNum;
        scene = 5;    
      }
    }
    popStyle();
  }

  void menuButton(){
    pushStyle();
    fill(230, 230, 230, 230);
    stroke(0);
    strokeWeight(5);
    ellipseMode(CENTER);
    imageMode(CENTER);
    ellipse(40, 40, 50, 50);
    image(menuImage, 40, 40, 75, 37.5);

    if (mouseX >= 15 && mouseX <= 65 && mouseY >= 15 && mouseY <= 65){
      fill(220, 220, 220, 150);
      ellipse(40, 40, 50, 50);
      
      if (mousePressed){
        scene = 7;
      }
    }
    popStyle();
  }
}

class Sprite {
  float x;
  float y;
  float w;
  float h;

  color fillColor;
  String fillText;
  String type;

  boolean connected;
  boolean bounce;
  float bounceSpeed;
  
  float speedX;
  float speedY;
  
  float g; //gravity
  float a; //air resistance 
  float f; //friction

  int controlSet;

 

  Sprite(float startX, float startY, color c, String t,int controls, String cT){
    x = startX;
    y = startY;
    w = 32;
    h = 32;

    fillColor = c;
    fillText = t;
    type = cT;

    speedX = 0;
    speedY = 0;

    connected = false;
    g = 0.6; 
    a = 0.1; 
    f = 0.2; 

    controlSet = controls;
  }
  //When the control keys are pressed, move in the direction of the key
  void update(){
    if (x < 0) {
      x+= 5;
    } else if (x + w > width){
      x -= 5;
    }
      
    if (controlSet == 1){
      if (left1){
        speedX = -5;
      } 
      if (right1){
        speedX = 5;
      } 

      if (up1 && connected){
        if (bounce) {speedY = bounceSpeed;}
        else {speedY = -11;}
        connected = false;
      } 
      
    } else if (controlSet == 2){
      if (left2){
        speedX = -5;
      } 
      if (right2){
        speedX = 5;
      } 

      if (up2 && connected){
        if (bounce) {speedY = bounceSpeed;}
        else {speedY = -11;}
        connected = false;
      }
    } 

    //If the sprite is not touching the platform, then activate gravity
    if (!connected){
      speedY += g; // Applies gravity when not touching a platform
    }
    

    //Applies air resistance to the ball
    if (!connected && speedX > 0){
      speedX -= a;
    } else if (!connected && speedX < 0){
      speedX += a;
    } 

    //Applies friction to the ball
    if (connected && speedX > 0){
      speedX -= f;
    } else if (connected && speedX < 0){
      speedX += f;
    } 

    //Making sure that the sprite stops rather than slides forever
    if (abs(speedX) <= 0.2) {
      speedX = 0;
    }

    //Make the x and y change based on the arrow keys that are pressed
    x += speedX;
    y += speedY;
  }

  //Display the sprite
  void display(){
    ellipseMode(CORNER);
    fill(fillColor);
    strokeWeight(2);
    stroke(0);
    ellipse(x, y, w, h);
    textSize(16);
    fill(0);
    text(fillText, x + w/2, y + h/2);
  }

  //When the sprite is touching the platform, make it stop and rest on the platform  
  void land(float pY, float pH){
    speedY = 0;
    y = pY - h;
    connected = true;
  }

  void collide(){
    speedX = 0;
    speedY = 0; 
  }

  void reset(){
    if (controlSet == 1) { x = 75; }
    else if(controlSet == 2){ x = 175; }

    y = height - 100;
  }
}

/*
if (y <= pY - pH){
  speedY = 0;

} else if (y - h >= pY - 5){
  speedY = 0;
  y = pY - h;
  connected = true;
}

*/


class Platform { //EDIT - MAKE FULLY SOLID - NO BOTTOM PASS-THROUGH
  float x;
  float y;
  float w;
  float h;

  Platform(float startX, float startY, float W, float H){
    x = startX;
    y = startY;
    w = W;
    h = H;
  }

  //Display the platform
  void display(){
    rectMode(CORNER);
    fill(0);
    strokeWeight(2);
    stroke(0);
    rect(x, y, w, h, h * 0.05, h * 0.05, h * 0.75, h * 0.75);
  }
}

class Portal {
  float x;
  float y;
  float w;
  float h;
  String type;

  Portal(float startX, float startY, String t){
    x = startX;
    y = startY;
    w = 50;
    h = 75;
    type = t;
  }

  //Display the portal
  void display(){
    color c = 0;
    int a = 200;
    rectMode(CENTER);
    strokeWeight(2);
    stroke(0);
    
    for (int i = 0; i < 5; i++){
      if (type == "blue") {c = color(50, 50, a);}
      else if (type == "red") {c = color(a, 50, 50);}
      
      fill(c);
      rect(x + 25, y + 37.5 + (5*i), w - (8*i), h - (8*i), 40, 40, 0, 0);
      a -= 20 * i;
      noStroke();
    }
  }
}

class Obstacle {
  float x; 
  float y;
  float w;
  float h;
  String type;
  color c;

  Obstacle(float startX, float startY, float W, float H, String t){
    x = startX;
    y = startY;
    w = W;
    h = H;
    type = t;
  }

  //Display the obstacle
  void display(){
    rectMode(CORNER);
    noStroke();
    if (type == "blue") {
      c = color(90, 90, 230);
    }
    else if (type == "red") {
      c = color(230, 90, 90);
    }

    fill(c);
    rect(x, y, w, h, h * 0.1, h * 0.1, h * 0.8, h * 0.8);
  }
}

class BouncePad {
  float x; 
  float y;
  float w;
  float h;
  float bounceSpeed;

  BouncePad(float startX, float startY, float speed){
    x = startX;
    y = startY;
    w = 60;
    h = 7;
    bounceSpeed = speed;
  }

  //Display the bounce pad
  void display(){
    rectMode(CORNER);
    fill(100, 190, 100);
    strokeWeight(2);
    stroke(120, 190, 120);
    rect(x, y, w, h);
  }
}






 /*
To do list:
- Optimize the level scenes by taking commonalities and moving them outside the seperate level ifs in order to elimante redundant repetition
- Make the 10 seperate levels with their platfroms
  - Make platform arrays for each level
  - Make it so that nothing can go past the border of the screen
  - Make a lose and win screen
    - lose screen should have retry or menu options
    - win screen should have a next level or menu options
- Make a function for the in between chemical equation solving
- Change color scheme
- Make explosion animation
- Make a puzzle solving system
- Complete Instructions Screen
- Make an options menu in levels
  - Make it let you restart the level, continue playing, or quit to main menu
- Make an enemy class (optional)
- Make a final boss (optional)
*/