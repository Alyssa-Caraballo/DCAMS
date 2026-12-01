# DCAMS (Disney Character & Attraction Management System)

## Overview
DCAMS is a Java-based desktop application built for Walt Disney World operations and casting coordinators to manage park attractions, operational statuses, and daily guest capacity. Utilizing an object-oriented architecture backed by an SQLite database ('dcams.db'), the system loads attraction records, uses CRUD operations, enforces input validation and exception handling, and performs custom projected guest throughput calculations across park location zones.

## Disney Character/Attraction Management System (DCAMS) — Setup & Run Guide

## 1. Front-End & Back-End Overview
* **Front-End:** Java Swing ('javax.swing') desktop GUI ('MainApplication.java' and 'MainFrame.java')
*	**Back-End:** SQLite database ('dcams.db') with export script ('dcams_export.sql') and JDBC logic ('DatabaseManager.java', 'AttractionManager.java')
*	**Runtime & IDE:** Java 17 (JDK 17), IntelliJ IDEA, and the SQLite JDBC driver ('sqlite-jdbc')

## 2. Setup
*	Install **JDK 17** and **IntelliJ IDEA**.
*	Open the project in IntelliJ IDEA: Click **File > Open** and select the 'DCAMS' project folder.
*	Ensure the **SQLite JDBC driver** is attached to the project:
*	Go to: **File > Project Structure > Libraries**.
*	Confirm 'sqlite-jdbc' is listed
*	Verify the **Project SDK** under **File > Project Structure > Project** is set to **Java 17.**

## 3. Preparing Back-End Database ('dcams.db')
*	Recreate from SQL script: Open **DB Browser for SQLite**, import/execute 'dcams_export.sql', and save changes to generate 'dcams.db' in the project directory.

## 4. Running the Application & Connecting to the Back-End
*	In IntelliJ IDEA, open 'src/com/dcams/main/MainApplication.java' and run 'main()'.
*	The Swing GUI window opens with an empty table by design
*	 Click **Browse & Load File...** in the GUI to open the 'JFileChooser' dialog.
*	 Select 'dcams.db' and click **Open** to connect 'DatabaseManager' and 'AttractionManager' to the SQLite database and load the attraction records into the table.
*	Test operations in the GUI:
    *	**Add:** Enter attraction fields and click Add New Record (invalid/empty inputs trigger validation messages).
    * **Update:** Select a row, edit values or toggle Is Active, and click Update Selected Record to add changes to SQLite and refresh the table.
    *	**Delete:** Select a row and click Remove Selected Record to delete it from the database and refresh the table.
    *	**Custom Calculation:** Run the projected guest throughput calculation for Disney World Parks from the database.

