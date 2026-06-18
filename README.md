Requirements
    Java 8 or higher (JDK)
    No external libraries required beyond standard Java (Swing for GUI, AWT for images)
    Internet connection to fetch game images from the API

How To Run : 
    1. Compile the Code : 
        javac com/perisic/heart/*.java com/perisic/heart/engine/*.java com/perisic/heart/peripherals/*.java
    2. Run the Application : 
        Run the main entry point : 
            java com.perisic.heart.HeartGameApp
    3. Folder Structure:
        src/main/java/com/perisic/heart/: Main app entry.
        src/main/java/com/perisic/heart/engine/: Core logic (GameEngine, Game, GameServer).
        src/main/java/com/perisic/heart/peripherals/: GUIs and data (LoginGUI, MenuGUI, GameGUI, RulesGUI, LoginData).
        data/: Stores users.txt and scores.txt (created automatically).
    4. Testing:
        Run on Easy mode for infinite lives.
        Images are fetched from the remote API—ensure internet is on.
        Data files are saved in data/ folder.

Notes : 
    No additional setup needed.
    If issues with image loading, check API URL in GameServer.java.

Credits
    Heart images and puzzle data are fetched from the remote API at https://marcconrad.com/uob/heart/api.php, provided by Dr.Marc Conrad from the University of Bedfordshire. Special thanks for making this educational resource available.