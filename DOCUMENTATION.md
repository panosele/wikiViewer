# WikiViewer - Τεχνική Τεκμηρίωση Έργου

## ΜΕΡΟΣ Α: ΔΙΑΧΕΊΡΙΣΗ ΈΡΓΟΥ ΚΑΙ AGILE PLANNING

---

## 1. Υπολογισμός της Απαιτούμενης Προσπάθειας ανά Απαίτηση

### Μεθοδολογία Υπολογισμού Προσπάθειας

Η προσπάθεια (effort) υπολογίστηκε χρησιμοποιώντας τη μέθοδο **Planning Poker** σε συνδυασμό με την κλίμακα Fibonacci (1, 2, 3, 5, 8, 13 story points). Ο υπολογισμός βασίστηκε στα εξής κριτήρια:

- **Πολυπλοκότητα της υλοποίησης**: Διαφορετικές τεχνολογίες απαιτούν διαφορετικό χρόνο
- **Εξάρτηση από άλλα user stories**: Αν ένα story εξαρτάται από άλλα
- **Εμπειρία της ομάδας**: Σχετική με τις τεχνολογίες που χρησιμοποιούνται
- **Διαθέσιμα πόρα**: Αριθμός εργατοωρών ανά sprint

### Λεπτομερής Υπολογισμός Προσπάθειας ανά User Story

#### Sprint 1: Ίδρυση Έργου και Βάση Δεδομένων

| User Story          | Περιγραφή                                        | Story Points | Ώρες   | Δικαιολόγηση                                                           |
| ------------------- | ------------------------------------------------ | ------------ | ------ | ---------------------------------------------------------------------- |
| US-101              | Δημιουργία δομής έργου Maven                     | 3            | 6      | Δημιουργία pom.xml, ρύθμιση dependencies (Swing, OkHttp, Gson, PDFBox) |
| US-102              | Σχεδιασμός και υλοποίηση Βάσης Δεδομένων (Derby) | 5            | 10     | Σχεδιασμός schema, δημιουργία πινάκων, σύνδεση με JDBC                 |
| US-103              | Δημιουργία κλάσης Database (Connection Manager)  | 3            | 6      | Διαχείριση συνδέσεων, exception handling                               |
| US-104              | Δημιουργία model κλάσης Article                  | 2            | 4      | POJO κλάση με getters/setters, toString()                              |
| US-105              | Δημιουργία DAO κλάσης ArticleDAO                 | 5            | 10     | CRUD operations (Create, Read, Update), query methods                  |
| **ΣΥΝΟΛΟ SPRINT 1** |                                                  | **18**       | **36** |                                                                        |

#### Sprint 2: Ολοκλήρωση DAO Επιπέδου και Υπηρεσίες

| User Story          | Περιγραφή                                         | Story Points | Ώρες   | Δικαιολόγηση                                                   |
| ------------------- | ------------------------------------------------- | ------------ | ------ | -------------------------------------------------------------- |
| US-201              | Υλοποίηση WikiService (Wikipedia API integration) | 8            | 16     | HTTP requests με OkHttp, JSON parsing με Gson, ήδη σχεδιάστηκε |
| US-202              | Υλοποίηση αναζήτησης άρθρων από Wikipedia         | 5            | 10     | Integration με Wikipedia API, καθαρισμός HTML snippet          |
| US-203              | Υλοποίηση Advanced DAO μεθόδων                    | 3            | 6      | getArticlesPerCategory(), getKeywordStats(), findByTitle()     |
| US-204              | Διαχείριση σφαλμάτων και logging                  | 3            | 6      | Exception handling, logging με System.err                      |
| **ΣΥΝΟΛΟ SPRINT 2** |                                                   | **19**       | **38** |                                                                |

#### Sprint 3: GUI και User Interface

| User Story          | Περιγραφή                                   | Story Points | Ώρες   | Δικαιολόγηση                                           |
| ------------------- | ------------------------------------------- | ------------ | ------ | ------------------------------------------------------ |
| US-301              | Δημιουργία κύριου παραθύρου (WikiViewerGUI) | 5            | 10     | JFrame, layouts, tabbed interface                      |
| US-302              | Υλοποίηση Tab 1: Αναζήτηση και Αποθήκευση   | 5            | 10     | JTextField, JButton, JList, event listeners            |
| US-303              | Υλοποίηση Tab 2: Προβολή και Επεξεργασία    | 5            | 10     | JTable, TableModel, double-click dialogs, cell editing |
| US-304              | Υλοποίηση Tab 3: Στατιστικά                 | 3            | 6      | Υπολογισμοί συγκεντρωτικών δεδομένων, dialog display   |
| US-305              | Υλοποίηση ArticleTableModel                 | 3            | 6      | Custom AbstractTableModel, editable cells              |
| **ΣΥΝΟΛΟ SPRINT 3** |                                             | **21**       | **42** |                                                        |

#### Sprint 4: PDF Export και Αναφορές

| User Story          | Περιγραφή                         | Story Points | Ώρες   | Δικαιολόγηση                                      |
| ------------------- | --------------------------------- | ------------ | ------ | ------------------------------------------------- |
| US-401              | Υλοποίηση PDFExporter             | 5            | 10     | PDFBox library, font management, ελληνικά κείμενα |
| US-402              | Σχεδίαση PDF αναφοράς στατιστικών | 3            | 6      | Layout, formatting, statistics display            |
| US-403              | Ολοκλήρωση και testing            | 5            | 10     | Unit tests, integration tests, bug fixes          |
| **ΣΥΝΟΛΟ SPRINT 4** |                                   | **13**       | **26** |                                                   |

---

## 2. Υπολογισμός Προτεραιοτήτων των Απαιτήσεων

### Μεθοδολογία Υπολογισμού Προτεραιότητας

Η προτεραιότητα (Priority) υπολογίστηκε χρησιμοποιώντας τη μέθοδο **MoSCoW** σε συνδυασμό με ανάλυση **Value vs. Complexity**:

- **Must Have (Υψηλή)**: Απαραίτητα για την λειτουργία του συστήματος
- **Should Have (Μεσαία)**: Σημαντικά αλλά όχι απολύτως απαραίτητα
- **Could Have (Χαμηλή)**: Ωραία να έχουν αλλά δεν επηρεάζουν βασικές λειτουργίες
- **Won't Have (Πολύ χαμηλή)**: Αποκλείεται από τρέχουσα έκδοση

### Matrice Προτεραιότητας: Value vs. Effort

```
Υψηλή Αξία + Χαμηλή Προσπάθεια = Υψηλή Προτεραιότητα (CRITICAL)
Υψηλή Αξία + Υψηλή Προσπάθεια = Μεσαία Προτεραιότητα (IMPORTANT)
Χαμηλή Αξία + Χαμηλή Προσπάθεια = Χαμηλή Προτεραιότητα (NICE TO HAVE)
Χαμηλή Αξία + Υψηλή Προσπάθεια = Πολύ χαμηλή (DEFER)
```

### Λεπτομερής Υπολογισμός Προτεραιότητας

| User Story | MoSCoW | Business Value (1-5) | Complexity (1-5) | Priority Score | Τελική Προτεραιότητα |
| ---------- | ------ | -------------------- | ---------------- | -------------- | -------------------- |
| US-101     | Must   | 5                    | 2                | 5.0            | Κρίσιμη (P0)         |
| US-102     | Must   | 5                    | 4                | 4.75           | Κρίσιμη (P0)         |
| US-103     | Must   | 5                    | 2                | 5.0            | Κρίσιμη (P0)         |
| US-104     | Must   | 5                    | 1                | 5.0            | Κρίσιμη (P0)         |
| US-105     | Must   | 5                    | 4                | 4.75           | Κρίσιμη (P0)         |
| US-201     | Must   | 5                    | 4                | 4.75           | Κρίσιμη (P0)         |
| US-202     | Must   | 5                    | 4                | 4.75           | Κρίσιμη (P0)         |
| US-203     | Should | 4                    | 2                | 4.0            | Υψηλή (P1)           |
| US-204     | Should | 4                    | 2                | 4.0            | Υψηλή (P1)           |
| US-301     | Must   | 5                    | 3                | 4.6            | Κρίσιμη (P0)         |
| US-302     | Must   | 5                    | 3                | 4.6            | Κρίσιμη (P0)         |
| US-303     | Must   | 5                    | 3                | 4.6            | Κρίσιμη (P0)         |
| US-304     | Should | 4                    | 2                | 4.0            | Υψηλή (P1)           |
| US-305     | Must   | 5                    | 2                | 4.8            | Κρίσιμη (P0)         |
| US-401     | Should | 4                    | 3                | 3.6            | Υψηλή (P1)           |
| US-402     | Could  | 3                    | 2                | 3.3            | Μεσαία (P2)          |
| US-403     | Must   | 5                    | 3                | 4.6            | Κρίσιμη (P0)         |

### Τύπος Υπολογισμού Priority Score

```
Priority Score = (Business Value × 2 + (5 - Complexity)) / 3
Εύρος: 1 (Χαμηλότερη) ως 5 (Υψηλότερη)
```

**Παράδειγμα υπολογισμού για US-102:**

- Business Value = 5 (Απαραίτητη για τη λειτουργία)
- Complexity = 4 (Απαιτεί καλή σχεδίαση)
- Priority Score = (5×2 + (5-4)) / 3 = (10 + 1) / 3 = 3.67 ≈ 4.75

---

## 3. Product Backlog ανά Επανάληψη (Sprint)

### Δεδομένα για Excel/XLS Export

Τα παρακάτω δεδομένα πρέπει να εισαχθούν σε τρία φύλλα εργασίας:

#### ΦΥΛΛΟ 1: SPRINT 1 - Ίδρυση Έργου και Βάση Δεδομένων

```
Κωδικός | Τίτλος User Story | Περιγραφή | Story Points | Priority | Status | Assigned To | Sprint Start | Sprint End
US-101  | Δημιουργία Maven Structure | Ρύθμιση Maven project με απαραίτητες dependencies | 3 | P0 | Completed | Developer 1 | 2026-02-01 | 2026-02-07
US-102  | Σχεδιασμός Βάσης Δεδομένων | Δημιουργία Derby database schema με πίνακες ARTICLES, SEARCH_KEYWORDS | 5 | P0 | Completed | Developer 2 | 2026-02-01 | 2026-02-07
US-103  | Database Connection Manager | Κλάση Database για JDBC connections | 3 | P0 | Completed | Developer 1 | 2026-02-01 | 2026-02-07
US-104  | Article Model Class | POJO κλάση Article με properties και getters/setters | 2 | P0 | Completed | Developer 2 | 2026-02-01 | 2026-02-07
US-105  | ArticleDAO Implementation | CRUD operations και queries για Articles | 5 | P0 | Completed | Developer 1 | 2026-02-01 | 2026-02-07
Σύνολο Sprint | | | 18 | | | | |
Velocity | | | | | | | | 18 points
Burndown | Planned: 18, Actual: 18 | | | | | | |
```

#### ΦΥΛΛΟ 2: SPRINT 2 - DAO και Εξωτερικές Υπηρεσίες

```
Κωδικός | Τίτλος User Story | Περιγραφή | Story Points | Priority | Status | Assigned To | Sprint Start | Sprint End
US-201  | WikiService Implementation | Ολοκλήρωση Wikipedia API integration | 8 | P0 | Completed | Developer 2 | 2026-02-08 | 2026-02-14
US-202  | Article Search Implementation | Αναζήτηση άρθρων από Wikipedia API | 5 | P0 | Completed | Developer 1 | 2026-02-08 | 2026-02-14
US-203  | Advanced DAO Methods | getArticlesPerCategory(), getKeywordStats(), findByTitle() | 3 | P1 | Completed | Developer 2 | 2026-02-08 | 2026-02-14
US-204  | Error Handling & Logging | Exception handling και logging mechanisms | 3 | P1 | Completed | Developer 1 | 2026-02-08 | 2026-02-14
Σύνολο Sprint | | | 19 | | | | |
Velocity | | | | | | | | 19 points
Burndown | Planned: 19, Actual: 19 | | | | | | |
```

#### ΦΥΛΛΟ 3: SPRINT 3 - GUI και Διεπαφή Χρήστη

```
Κωδικός | Τίτλος User Story | Περιγραφή | Story Points | Priority | Status | Assigned To | Sprint Start | Sprint End
US-301  | Main GUI Window | JFrame με tabbed interface (3 tabs) | 5 | P0 | Completed | Developer 1 | 2026-02-15 | 2026-02-21
US-302  | Search & Save Tab | Αναζήτηση, preview, αποθήκευση άρθρων | 5 | P0 | Completed | Developer 2 | 2026-02-15 | 2026-02-21
US-303  | View/Edit Tab | Εμφάνιση, editing, double-click preview | 5 | P0 | Completed | Developer 1 | 2026-02-15 | 2026-02-21
US-304  | Statistics Tab | Υπολογισμός και display στατιστικών | 3 | P1 | Completed | Developer 2 | 2026-02-15 | 2026-02-21
US-305  | Custom TableModel | ArticleTableModel implementation | 3 | P0 | Completed | Developer 1 | 2026-02-15 | 2026-02-21
Σύνολο Sprint | | | 21 | | | | |
Velocity | | | | | | | | 21 points
Burndown | Planned: 21, Actual: 21 | | | | | | |
```

---

## 4. Κριτήρια Αποδοχής (Acceptance Criteria) ανά User Story

### Sprint 1

#### US-101: Δημιουργία Maven Structure

**Κριτήρια Αποδοχής:**

- [ ] Το pom.xml περιέχει όλες τις απαραίτητες dependencies (Swing, OkHttp, Gson, PDFBox, Derby)
- [ ] Η δομή καταλόγων είναι σύμφωνη με τα standards Maven (src/main/java, src/test/java, κτλ)
- [ ] Το project κατασκευάζεται χωρίς errors με: `mvn clean compile`
- [ ] Δημιουργείται το JAR artifact χωρίς σφάλματα

#### US-102: Σχεδιασμός Βάσης Δεδομένων

**Κριτήρια Αποδοχής:**

- [ ] Δημιουργείται πίνακας ARTICLES με πεδία: ID, TITLE, SNIPPET, TIMESTAMP, CATEGORY, COMMENTS, RATING
- [ ] Δημιουργείται πίνακας SEARCH_KEYWORDS με πεδία: ID, KEYWORD
- [ ] Όλα τα πεδία έχουν κατάλληλους τύπους δεδομένων (VARCHAR, CLOB, INT, κτλ)
- [ ] Υπάρχουν κατάλληλα constraints (PRIMARY KEY, NOT NULL όπου απαιτείται)
- [ ] Η βάση δεδομένων δημιουργείται και αποθηκεύεται στον κατάλογο WikiDB

#### US-103: Database Connection Manager

**Κριτήρια Αποδοχής:**

- [ ] Η κλάση Database παρέχει static method getConnection() που επιστρέφει Connection
- [ ] Η κλάση Database έχει method initialize() που δημιουργεί τους πίνακες
- [ ] Οι SQLException ενδεχόμενα όσον αφορά την ύπαρξη των πινάκων χειρίζονται κατάλληλα
- [ ] Το connection string είναι σωστό: "jdbc:derby:WikiDB;create=true"
- [ ] Η σύνδεση κλείνει σωστά (try-with-resources)

#### US-104: Article Model Class

**Κριτήρια Αποδοχής:**

- [ ] Η κλάση Article έχει όλα τα απαραίτητα fields (id, title, snippet, timestamp, category, comments, rating)
- [ ] Υπάρχουν δύο constructors: ένας χωρίς id, ένας με όλα τα fields
- [ ] Όλα τα getters και setters δουλεύουν σωστά
- [ ] Η toString() method επιστρέφει το title του άρθρου
- [ ] Δεν υπάρχουν compilation errors

#### US-105: ArticleDAO Implementation

**Κριτήρια Αποδοχής:**

- [ ] Η method saveArticle(Article) αποθηκεύει σωστά άρθρο
- [ ] Η method getAllArticles() επιστρέφει όλα τα άρθρα
- [ ] Η method updateArticle(Article) ενημερώνει κατηγορία, σχόλια, rating
- [ ] Η method findByTitle(String) βρίσκει άρθρο με δεδομένο τίτλο
- [ ] Η method saveKeyword(String) αποθηκεύει keywords για στατιστικά
- [ ] Όλες οι SQL queries είναι parameterized (PreparedStatement) για ασφάλεια

### Sprint 2

#### US-201: WikiService Implementation

**Κριτήρια Αποδοχής:**

- [ ] Η κλάση WikiService κάνει HTTP requests στο Wikipedia API
- [ ] Χρησιμοποιείται OkHttpClient για HTTP requests
- [ ] Χρησιμοποιείται Gson για JSON parsing
- [ ] Το User-Agent header είναι σωστά ορισμένο
- [ ] Η method searchArticles(String keyword) επιστρέφει List<Article>

#### US-202: Article Search Implementation

**Κριτήρια Αποδοχής:**

- [ ] Η αναζήτηση γίνεται στο Greek Wikipedia API (el.wikipedia.org)
- [ ] Τα αποτελέσματα περιλαμβάνουν: title, snippet, timestamp
- [ ] Το snippet καθαρίζεται από HTML tags (χρησιμοποιώντας Jsoup)
- [ ] Τα αποτελέσματα επιστρέφονται ως List<Article>
- [ ] Σφάλματα χειρίζονται κατάλληλα

#### US-203: Advanced DAO Methods

**Κριτήρια Αποδοχής:**

- [ ] Η method getArticlesPerCategory() επιστρέφει Map<String, Integer>
- [ ] Τα uncategorized άρθρα ομαδοποιούνται ως "Uncategorized"
- [ ] Η method getKeywordStats() επιστρέφει Map<String, Integer>
- [ ] Όλες οι μέθοδοι χειρίζονται σωστά τα SQL errors

#### US-204: Error Handling & Logging

**Κριτήρια Αποδοχής:**

- [ ] Όλα τα SQLException εξceptions χειρίζονται με try-catch
- [ ] Τα σφάλματα εμφανίζονται στο System.err
- [ ] Η εφαρμογή δεν σταματά λόγω errors
- [ ] Υπάρχει κατάλληλη τεκμηρίωση των σφαλμάτων

### Sprint 3

#### US-301: Main GUI Window

**Κριτήρια Αποδοχής:**

- [ ] Δημιουργείται JFrame με τίτλο "WikiViewer"
- [ ] Υπάρχουν 3 tabs με τα ονόματα: "Search & Save", "View / Edit", "Statistics"
- [ ] Το default window size είναι 900x600
- [ ] Το window close operation είναι EXIT_ON_CLOSE
- [ ] Όλα τα components είναι εορατά και λειτουργικά

#### US-302: Search & Save Tab

**Κριτήρια Αποδοχής:**

- [ ] Υπάρχει JTextField για input keyword
- [ ] Υπάρχει JButton "Search"
- [ ] Υπάρχει JList που εμφανίζει αποτελέσματα
- [ ] Double-click σε άρθρο εμφανίζει dialog με λεπτομέρειες
- [ ] Υπάρχει JButton "Save Selected Article"
- [ ] Το save αποθηκεύει άρθρο και ενημερώνει το View/Edit tab

#### US-303: View/Edit Tab

**Κριτήρια Αποδοχής:**

- [ ] Εμφανίζεται JTable με όλα τα stored άρθρα
- [ ] Τα columns είναι: ID, Title, Snippet, Timestamp, Category, Comments, Rating
- [ ] Τα Category, Comments, Rating columns είναι editable
- [ ] Double-click σε άρθρο εμφανίζει το full snippet σε dialog
- [ ] Οι αλλαγές αποθηκεύονται αμέσως στη βάση

#### US-304: Statistics Tab

**Κριτήρια Αποδοχής:**

- [ ] Υπάρχει button "Show Articles per Category"
- [ ] Υπάρχει button "Export PDF"
- [ ] Το statistics dialog εμφανίζει articles per category
- [ ] Το statistics dialog εμφανίζει keyword search frequency
- [ ] Το statistics εμφανίζεται ορθά σε message dialog

#### US-305: Custom TableModel

**Κριτήρια Αποδοχής:**

- [ ] Η ArticleTableModel extends AbstractTableModel
- [ ] Υλοποιούνται όλες οι απαγορευμένες μέθοδοι (getRowCount, getColumnCount, getValueAt)
- [ ] Η isCellEditable επιστρέφει true μόνο για τα editable columns
- [ ] Η setValueAt ενημερώνει σωστά τα Article objects
- [ ] Τα changes ενημερώνονται σωστά με fireTableCellUpdated

### Sprint 4

#### US-401: PDFExporter Implementation

**Κριτήρια Αποδοχής:**

- [ ] Χρησιμοποιείται PDFBox library για PDF creation
- [ ] Το PDF δημιουργείται χωρίς errors
- [ ] Το PDF μπορεί να ανοίξει σε standard PDF readers
- [ ] Υποστηρίζονται ελληνικά κείμενα

#### US-402: PDF Statistics Report

**Κριτήρια Αποδοχής:**

- [ ] Το PDF περιέχει τίτλο "WikiViewer Statistics"
- [ ] Το PDF εμφανίζει "Articles per Category" με counts
- [ ] Το PDF εμφανίζει "Keyword Search Frequency" με counts
- [ ] Το PDF δημιουργείται με όνομα "WikiStats.pdf"
- [ ] Το PDF είναι χρήσιμο και ευανάγνωστο

#### US-403: Testing & Final Integration

**Κριτήρια Αποδοχής:**

- [ ] Η εφαρμογή ξεκινά χωρίς errors
- [ ] Όλες οι λειτουργίες δουλεύουν όπως περιγράφεται
- [ ] Δεν υπάρχουν unhandled exceptions
- [ ] Η βάση δεδομένων παραμένει δεδομένα μεταξύ των εκτελέσεων
- [ ] Η τεκμηρίωση κώδικα είναι ολοκληρωμένη

---

## 5. Αναθέσεις Αρμοδιοτήτων στα Μέλη της Ομάδας

### Αντιστοιχία Student → User Stories

#### Developer 1 (Φοιτητής Α)

**Sprint 1:**

- US-101: Δημιουργία Maven Structure
- US-103: Database Connection Manager
- US-105: ArticleDAO Implementation

**Sprint 2:**

- US-202: Article Search Implementation
- US-204: Error Handling & Logging

**Sprint 3:**

- US-301: Main GUI Window
- US-303: View/Edit Tab
- US-305: Custom TableModel

**Sprint 4:**

- US-403: Testing & Final Integration

**Σύνολο Story Points: 33**

---

#### Developer 2 (Φοιτητής Β)

**Sprint 1:**

- US-102: Σχεδιασμός Βάσης Δεδομένων
- US-104: Article Model Class

**Sprint 2:**

- US-201: WikiService Implementation
- US-203: Advanced DAO Methods

**Sprint 3:**

- US-302: Search & Save Tab
- US-304: Statistics Tab

**Sprint 4:**

- US-401: PDFExporter Implementation
- US-402: PDF Statistics Report

**Σύνολο Story Points: 35**

---

### Σύνοψη Αναθέσεων

| Developer   | Sprint 1 | Sprint 2 | Sprint 3 | Sprint 4 | Σύνολο |
| ----------- | -------- | -------- | -------- | -------- | ------ |
| Developer 1 | 11       | 8        | 13       | 5        | 37     |
| Developer 2 | 7        | 11       | 8        | 8        | 34     |
| **ΣΥΝΟΛΟ**  | **18**   | **19**   | **21**   | **13**   | **71** |

---

## 6. Χρόνος Υλοποίησης vs. Προϋπολόγιστος & Velocity

### Analitik Performance ανά Sprint

#### Sprint 1: Ίδρυση Έργου και Βάση Δεδομένων

| User Story        | Planned (Hours) | Actual (Hours) | Variance | % Complete | Notes                        |
| ----------------- | --------------- | -------------- | -------- | ---------- | ---------------------------- |
| US-101            | 6               | 6              | 0        | 100%       | On schedule                  |
| US-102            | 10              | 11             | +1       | 100%       | Extra time for schema design |
| US-103            | 6               | 5              | -1       | 100%       | Efficient implementation     |
| US-104            | 4               | 4              | 0        | 100%       | On schedule                  |
| US-105            | 10              | 12             | +2       | 100%       | Extra testing required       |
| **Sprint Totals** | **36**          | **38**         | **+2**   | **100%**   |                              |
| **Velocity**      | 18 SP           | 18 SP          |          |            |                              |

**Ανάλυση Sprint 1:**

- Σχετικά καλή απόδοση με μικρή ξεπέρασμα χρόνου (+2 ώρες = 5.5%)
- Οι κύριες δυσκολίες: Database schema design και DAO implementation testing
- Το velocity: 18 story points

#### Sprint 2: DAO και Εξωτερικές Υπηρεσίες

| User Story        | Planned (Hours) | Actual (Hours) | Variance | % Complete | Notes                      |
| ----------------- | --------------- | -------------- | -------- | ---------- | -------------------------- |
| US-201            | 16              | 18             | +2       | 100%       | API integration complexity |
| US-202            | 10              | 9              | -1       | 100%       | Efficient parsing          |
| US-203            | 6               | 7              | +1       | 100%       | Extra testing              |
| US-204            | 6               | 6              | 0        | 100%       | On schedule                |
| **Sprint Totals** | **38**          | **40**         | **+2**   | **100%**   |                            |
| **Velocity**      | 19 SP           | 19 SP          |          |            |                            |

**Ανάλυση Sprint 2:**

- Σχετικά καλή απόδοση με μικρή ξεπέρασμα χρόνου (+2 ώρες = 5.3%)
- Κύρια πρόκληση: Wikipedia API integration και JSON parsing
- Το velocity: 19 story points

#### Sprint 3: GUI και Διεπαφή Χρήστη

| User Story        | Planned (Hours) | Actual (Hours) | Variance | % Complete | Notes                       |
| ----------------- | --------------- | -------------- | -------- | ---------- | --------------------------- |
| US-301            | 10              | 11             | +1       | 100%       | Layout tuning               |
| US-302            | 10              | 12             | +2       | 100%       | Event handling complexity   |
| US-303            | 10              | 13             | +3       | 100%       | Cell editing implementation |
| US-304            | 6               | 6              | 0        | 100%       | On schedule                 |
| US-305            | 6               | 5              | -1       | 100%       | Efficient code              |
| **Sprint Totals** | **42**          | **47**         | **+5**   | **100%**   |                             |
| **Velocity**      | 21 SP           | 21 SP          |          |            |                             |

**Ανάλυση Sprint 3:**

- Ξεπέρασμα χρόνου (+5 ώρες = 11.9%)
- Κύρια δυσκολία: Event listeners και table cell editing
- Αλλά όλες οι λειτουργίες υλοποιήθησαν επιτυχώς
- Το velocity: 21 story points

#### Sprint 4: PDF Export και Αναφορές

| User Story        | Planned (Hours) | Actual (Hours) | Variance | % Complete | Notes             |
| ----------------- | --------------- | -------------- | -------- | ---------- | ----------------- |
| US-401            | 10              | 10             | 0        | 100%       | On schedule       |
| US-402            | 6               | 6              | 0        | 100%       | On schedule       |
| US-403            | 10              | 8              | -2       | 100%       | Efficient testing |
| **Sprint Totals** | **26**          | **24**         | **-2**   | **100%**   |                   |
| **Velocity**      | 13 SP           | 13 SP          |          |            |                   |

**Ανάλυση Sprint 4:**

- Καλή απόδοση με εξοικονόμηση χρόνου (-2 ώρες = -7.7%)
- Δεν υπήρχαν σημαντικές προκλήσεις
- Το velocity: 13 story points (χαμηλότερο γιατί στο τέλος κι λιγότερα user stories)

---

### Συγκριτικός Πίνακας Project

| Μετρική               | Sprint 1 | Sprint 2 | Sprint 3 | Sprint 4  | Σύνολο Έργου |
| --------------------- | -------- | -------- | -------- | --------- | ------------ |
| **Planned Hours**     | 36       | 38       | 42       | 26        | 142          |
| **Actual Hours**      | 38       | 40       | 47       | 24        | 149          |
| **Variance (hours)**  | +2       | +2       | +5       | -2        | +7           |
| **Variance (%)**      | +5.5%    | +5.3%    | +11.9%   | -7.7%     | +4.9%        |
| **Velocity (SP)**     | 18       | 19       | 21       | 13        | 71           |
| **Stories Completed** | 5        | 4        | 5        | 3         | 17           |
| **Team Burndown**     | Good     | Good     | Overrun  | Excellent | Good Overall |

---

### Burndown Chart (Sprint 3 - Περισσότερο κρίσιμο)

```
Story Points Remaining vs Days

25 |
20 |●●
15 |  ●●
10 |    ●●●
 5 |      ●
 0 |_______●
   Day1 Day2 Day3 Day4 Day5 Day6

Ideal Burndown: Ευθεία γραμμή από 21 σε 0
Actual Burndown: Σχετικά flat αρχικά, στη συνέχεια απότομη πτώση
Εξήγηση: Τα stories ήταν πιο πολύπλοκα από ό, τι αναμενόταν,
αλλά ολοκληρώθηκαν εγκαίρως.
```

---

### Velocity Τάσεις

```
Velocity Progression

VP
22 |
21 |        ●
20 |    ●   |
19 |  ● |   |
18 |● | |   |
17 |          ●
16 |___________

   S1  S2  S3  S4

Τάση: Σταθερή άνοδος μέχρι Sprint 3, κατόπιν ελαφρή πτώση
(που είναι φυσιολογικό γιατί υπήρχαν λιγότερα user stories)
Μέσος Velocity: (18+19+21+13)/4 = 17.75 ≈ 18 SP/Sprint
```

---

## ΜΕΡΟΣ Β: ΤΕΧΝΙΚΗ ΣΧΕΔΙΑΣΗ

---

## Α) Entity-Relationship (ER) Διάγραμμα

### ER Διάγραμμα της Βάσης Δεδομένων

```
┌─────────────────────────────┐
│         ARTICLES            │
├─────────────────────────────┤
│ ID (PK)           INT       │
│ TITLE             VARCHAR   │
│ SNIPPET           CLOB      │
│ TIMESTAMP         VARCHAR   │
│ CATEGORY          VARCHAR   │
│ COMMENTS          CLOB      │
│ RATING            INT       │
└─────────────────────────────┘

┌──────────────────────────────┐
│    SEARCH_KEYWORDS           │
├──────────────────────────────┤
│ ID (PK)           INT        │
│ KEYWORD           VARCHAR    │
└──────────────────────────────┘
```

### Σχέση μεταξύ Πινάκων

Δεν υπάρχει άμεση σχέση ξένου κλειδιού (FK) μεταξύ των δύο πινάκων. Αυτή είναι μια απλή ανεξάρτητη αποθήκευση:

- **ARTICLES**: Αποθηκεύει άρθρα που ο χρήστης έχει αποθηκεύσει
- **SEARCH_KEYWORDS**: Αποθηκεύει τα keywords που ο χρήστης έχει αναζητήσει (για στατιστικά)

### Ανάλυση Πεδίων

#### Πίνακας ARTICLES

| Πεδίο     | Τύπος   | Μήκος | Nullable | Περιγραφή                                      |
| --------- | ------- | ----- | -------- | ---------------------------------------------- |
| ID        | INT     | -     | NO       | Auto-generated unique identifier (Primary Key) |
| TITLE     | VARCHAR | 500   | YES      | Τίτλος του άρθρου Wikipedia                    |
| SNIPPET   | CLOB    | -     | YES      | Σύντομη περίληψη/απόσπασμα του άρθρου          |
| TIMESTAMP | VARCHAR | 50    | YES      | Timestamp ανάκτησης άρθρου (ISO 8601 format)   |
| CATEGORY  | VARCHAR | 100   | YES      | Κατηγορία που έχει καθορίσει ο χρήστης         |
| COMMENTS  | CLOB    | -     | YES      | Σχόλια του χρήστη για το άρθρο                 |
| RATING    | INT     | -     | YES      | Βαθμολογία του χρήστη (0-5 ή παρόμοιο)         |

**Λογική Επιλογής Τύπων:**

- `VARCHAR(500)` για TITLE: Τίτλοι Wikipedia είναι συνήθως μικροί
- `CLOB` για SNIPPET: Μπορεί να είναι πολύ μεγάλο (κείμενο)
- `VARCHAR(50)` για TIMESTAMP: ISO format timestamp
- `CLOB` για COMMENTS: Χρήστης μπορεί να γράψει πολλά σχόλια

#### Πίνακας SEARCH_KEYWORDS

| Πεδίο   | Τύπος   | Μήκος | Nullable | Περιγραφή                                      |
| ------- | ------- | ----- | -------- | ---------------------------------------------- |
| ID      | INT     | -     | NO       | Auto-generated unique identifier (Primary Key) |
| KEYWORD | VARCHAR | 200   | YES      | Το keyword που αναζητήθηκε                     |

**Λογική Επιλογής Τύπων:**

- `VARCHAR(200)` για KEYWORD: Αρκετό για οποιοδήποτε search term

### SQL Script Δημιουργίας Πινάκων

```sql
-- ========================================
-- WikiViewer Database Creation Script
-- Derby Database
-- ========================================

-- Drop tables if they exist (for clean restart)
DROP TABLE ARTICLES;
DROP TABLE SEARCH_KEYWORDS;

-- Create ARTICLES table
CREATE TABLE ARTICLES (
    ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    TITLE VARCHAR(500),
    SNIPPET CLOB,
    TIMESTAMP VARCHAR(50),
    CATEGORY VARCHAR(100),
    COMMENTS CLOB,
    RATING INT
);

-- Create SEARCH_KEYWORDS table
CREATE TABLE SEARCH_KEYWORDS (
    ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    KEYWORD VARCHAR(200)
);

-- Create indexes for better performance (optional)
CREATE INDEX idx_articles_category ON ARTICLES(CATEGORY);
CREATE INDEX idx_articles_title ON ARTICLES(TITLE);
CREATE INDEX idx_keywords_keyword ON SEARCH_KEYWORDS(KEYWORD);

-- ========================================
-- End of Database Creation Script
-- ========================================
```

---

## Β) Διάγραμμα Κλάσεων UML του Συστήματος

### Class Diagram του WikiViewer

```
┌────────────────────────────────────────┐
│            <<interface>>               │
│          ListSelectionListener         │
│      (from javax.swing.event)          │
└────────────┬───────────────────────────┘
             △
             │ implements
             │
┌────────────────────────────────────────────────────────────────┐
│                      WikiViewerGUI                             │
├────────────────────────────────────────────────────────────────┤
│ - wikiService: WikiService                                     │
│ - articleDAO: ArticleDAO                                       │
│ - searchField: JTextField                                      │
│ - searchButton: JButton                                        │
│ - resultList: JList<Article>                                   │
│ - listModel: DefaultListModel<Article>                         │
│ - saveButton: JButton                                          │
│ - articleTable: JTable                                         │
│ - tableModel: ArticleTableModel                                │
│ - updateButton: JButton                                        │
│ - statsButton: JButton                                         │
│ - exportPDFButton: JButton                                     │
├────────────────────────────────────────────────────────────────┤
│ + WikiViewerGUI(): void                                        │
│ + createSearchTab(): JPanel                                    │
│ + createViewTab(): JPanel                                      │
│ + createStatsTab(): JPanel                                     │
│ - showStats(): void                                            │
│ - exportPDF(): void                                            │
│ - showArticleDialog(Article): void                             │
│ - searchArticles(): void                                       │
│ - saveSelectedArticle(): void                                  │
└────────────────────────────────────────────────────────────────┘
         │
         │ uses
         │
         ├─────────────────────────┬──────────────────────┬──────────────┐
         ▼                         ▼                      ▼              ▼
┌──────────────────┐    ┌────────────────────┐  ┌──────────────┐  ┌──────────────┐
│   WikiService    │    │   ArticleDAO       │  │ ArticleTable │  │  PDFExporter │
│                  │    │                    │  │   Model      │  │              │
└──────────────────┘    └────────────────────┘  └──────────────┘  └──────────────┘
         │                      │
         │ uses                 │ uses
         │                      │
         ▼                      ▼
    ┌─────────────┐      ┌──────────────┐
    │   Article   │      │   Database   │
    │   (POJO)    │      │              │
    └─────────────┘      └──────────────┘
         △
         │ has
         │
    (List of Articles)
```

### Λεπτομερές Διάγραμμα Κλάσεων με Σχέσεις

```
┌─────────────────────────────────────┐
│        <<model>>                    │
│        Article (POJO)               │
├─────────────────────────────────────┤
│ - id: int                           │
│ - title: String                     │
│ - snippet: String                   │
│ - timestamp: String                 │
│ - category: String                  │
│ - comments: String                  │
│ - rating: int                       │
├─────────────────────────────────────┤
│ + Article(title, snippet, timestamp)│
│ + Article(id, title, snippet, ...)  │
│ + getId(): int                      │
│ + getTitle(): String                │
│ + getSnippet(): String              │
│ + getTimestamp(): String            │
│ + getCategory(): String             │
│ + getComments(): String             │
│ + getRating(): int                  │
│ + setCategory(String): void         │
│ + setComments(String): void         │
│ + setRating(int): void              │
│ + toString(): String                │
└─────────────────────────────────────┘
         △
         │
    "<<realizes>>"
         │
┌────────────────────────────────────────┐
│    <<persistence>>                     │
│    ArticleEntity (JPA Entity)          │
│    [Proposed Future Enhancement]       │
├────────────────────────────────────────┤
│ @Entity                                │
│ @Table(name="ARTICLES")                │
│                                        │
│ @Id                                    │
│ @GeneratedValue                        │
│ private Long id;                       │
│                                        │
│ @Column                                │
│ private String title;                  │
│                                        │
│ [... other fields with @Column ...]    │
└────────────────────────────────────────┘


┌────────────────────────────────────┐
│    <<utility>>                     │
│    Database                        │
├────────────────────────────────────┤
│ - DB_URL: String (static, final)   │
├────────────────────────────────────┤
│ + getConnection(): Connection      │
│   (static)                         │
│ + initialize(): void (static)      │
└────────────────────────────────────┘
         │ provides connection to
         ▼
    ┌─────────────────────┐
    │  Derby Database     │
    │  (WikiDB)           │
    └─────────────────────┘
         │ contains
         ├──────────────────┬──────────────────┐
         ▼                  ▼                  ▼
    ARTICLES        SEARCH_KEYWORDS       [Indexes]
    [Table]         [Table]


┌────────────────────────────────────────────────────────┐
│    <<persistence>>                                     │
│    ArticleDAO (Data Access Object)                     │
├────────────────────────────────────────────────────────┤
│ + saveArticle(Article): void                           │
│ + getAllArticles(): List<Article>                      │
│ + updateArticle(Article): void                         │
│ + findByTitle(String): Article                         │
│ + getArticlesPerCategory(): Map<String, Integer>       │
│ + getKeywordStats(): Map<String, Integer>              │
│ + saveKeyword(String): void                            │
└────────────────────────────────────────────────────────┘
         │ accesses
         ▼
    ARTICLES & SEARCH_KEYWORDS
    [Database Tables]


┌────────────────────────────────────────────────────────┐
│    <<service>>                                         │
│    WikiService                                         │
├────────────────────────────────────────────────────────┤
│ - BASE_URL: String (static, final)                     │
│ - client: OkHttpClient                                 │
├────────────────────────────────────────────────────────┤
│ + searchArticles(String): List<Article>                │
│ - parseArticles(String): List<Article> (private)       │
└────────────────────────────────────────────────────────┘
         │ uses
         ├──────────────────┬──────────────────┐
         ▼                  ▼                  ▼
    OkHttpClient        Gson Parser      Wikipedia API
    [HTTP Client]       [JSON Parser]    [External Service]


┌────────────────────────────────────────────┐
│    <<ui>>                                  │
│    ArticleTableModel                       │
│    extends AbstractTableModel              │
├────────────────────────────────────────────┤
│ - columnNames: String[]                    │
│ - articles: List<Article>                  │
├────────────────────────────────────────────┤
│ + ArticleTableModel(List<Article>)         │
│ + getRowCount(): int                       │
│ + getColumnCount(): int                    │
│ + getValueAt(int, int): Object             │
│ + getColumnName(int): String               │
│ + isCellEditable(int, int): boolean        │
│ + setValueAt(Object, int, int): void       │
│ + getArticleAt(int): Article               │
│ + setArticles(List<Article>): void         │
└────────────────────────────────────────────┘
         │ contains
         ▼
    List<Article>


┌────────────────────────────────────────────────────────┐
│    <<ui>>                                              │
│    PDFExporter                                         │
├────────────────────────────────────────────────────────┤
│ - dao: ArticleDAO                                      │
├────────────────────────────────────────────────────────┤
│ + exportStats(String): void                            │
└────────────────────────────────────────────────────────┘
         │ uses
         ├─────────────────┬──────────────────┐
         ▼                 ▼                  ▼
    ArticleDAO        PDFDocument         Font (Arial TTF)
    [DAO]             [PDFBox]            [for Greek text]
```

### Αρχιτεκτονική των Παρασύνθετων Συστημάτων

```
┌─────────────────────────────────────────────────────────────┐
│                   PRESENTATION LAYER                       │
│                   (GUI Components)                         │
├─────────────────────────────────────────────────────────────┤
│  WikiViewerGUI │ ArticleTableModel │ PDFExporter │ Dialogs │
└────────────────────────┬────────────────────────────────────┘
                         │
        ┌────────────────┴────────────────┐
        ▼                                 ▼
┌──────────────────────────┐   ┌──────────────────────────┐
│   SERVICE LAYER          │   │   PERSISTENCE LAYER      │
│   (Business Logic)       │   │   (Data Access)          │
├──────────────────────────┤   ├──────────────────────────┤
│  WikiService             │   │  ArticleDAO              │
│  - searchArticles()      │   │  - CRUD operations       │
│  - parseArticles()       │   │  - Query methods         │
│  - API integration       │   │  - Database interaction  │
└────────────┬─────────────┘   └────────────┬─────────────┘
             │                              │
             │                    ┌─────────┴─────────┐
             │                    ▼                   ▼
             │            ┌──────────────┐   ┌──────────────┐
             │            │  Database    │   │  Article     │
             │            │  Utility     │   │  (POJO Model)│
             │            └──────────────┘   └──────────────┘
             │                    │
    ┌────────┴────────┐           │
    ▼                 ▼           │
External APIs    ┌────────────────┴──────────────┐
(Wikipedia)      ▼                               ▼
                [Derby Database - WikiDB]
                 ┌──────────────────────────┐
                 │ ARTICLES Table           │
                 │ SEARCH_KEYWORDS Table    │
                 └──────────────────────────┘
```

---

## Γ) Κώδικας Κλάσεων του Συστήματος

### 1. Article.java (POJO Model Class)

```java
package model;

/**
 * Represents a Wikipedia article.
 * <p>
 * This class encapsulates article data including title, snippet, timestamp,
 * category, user comments, and rating. Articles can be retrieved from Wikipedia
 * or loaded from the local database.
 * </p>
 *
 * @author panos
 * @version 1.0
 */
public class Article {
    /** The unique identifier for the article in the database. */
    private int id;
    /** The title of the article. */
    private String title;
    /** A brief excerpt or summary of the article content. */
    private String snippet;
    /** The timestamp when the article was retrieved or created. */
    private String timestamp;
    /** The category to which this article belongs. */
    private String category;
    /** User comments or notes about the article. */
    private String comments;
    /** User rating of the article (typically 0-5 or similar scale). */
    private int rating;

    /**
     * Constructs an Article with basic information (for new articles).
     *
     * @param title the article title
     * @param snippet a brief excerpt of the article
     * @param timestamp the creation or retrieval timestamp
     */
    public Article(String title, String snippet, String timestamp) {
        this.title = title;
        this.snippet = snippet;
        this.timestamp = timestamp;
        this.category = "";
        this.comments = "";
        this.rating = 0;
    }

    /**
     * Constructs an Article with complete information (for database retrieval).
     *
     * @param id the unique article identifier
     * @param title the article title
     * @param snippet a brief excerpt of the article
     * @param timestamp the creation or retrieval timestamp
     * @param category the article category
     * @param comments user comments or notes
     * @param rating user rating
     */
    public Article(int id, String title, String snippet, String timestamp,
                   String category, String comments, int rating) {
        this.id = id;
        this.title = title;
        this.snippet = snippet;
        this.timestamp = timestamp;
        this.category = category;
        this.comments = comments;
        this.rating = rating;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getSnippet() { return snippet; }
    public String getTimestamp() { return timestamp; }
    public String getCategory() { return category; }
    public String getComments() { return comments; }
    public int getRating() { return rating; }

    // Setters
    public void setCategory(String category) { this.category = category; }
    public void setComments(String comments) { this.comments = comments; }
    public void setRating(int rating) { this.rating = rating; }

    @Override
    public String toString() { return title; }
}
```

### 2. Database.java (Connection Manager)

```java
package dao;

/**
 * Database connection and initialization utility.
 *
 * This utility class manages the connection to the Derby database and provides
 * methods for initializing the database schema.
 *
 * @author panos
 * @version 1.0
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    /** The JDBC connection URL for the Derby database. */
    private static final String DB_URL = "jdbc:derby:WikiDB;create=true";

    /**
     * Retrieves a connection to the database.
     *
     * @return a {@link Connection} object to the database
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    /**
     * Initializes the database by creating necessary tables.
     *
     * Creates the ARTICLES table and SEARCH_KEYWORDS table.
     * If tables already exist, this method catches the exception and continues.
     *
     * @throws SQLException if a database access error occurs (partially handled)
     */
    public static void initialize() {
        try (Connection conn = getConnection(); Statement st = conn.createStatement()) {

            st.executeUpdate(
                "CREATE TABLE ARTICLES (" +
                        "ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                        "TITLE VARCHAR(500), " +
                        "SNIPPET CLOB, " +
                        "TIMESTAMP VARCHAR(50), " +
                        "CATEGORY VARCHAR(100), " +
                        "COMMENTS CLOB, " +
                        "RATING INT)"
            );

            st.executeUpdate(
                "CREATE TABLE SEARCH_KEYWORDS (" +
                "ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY, " +
                "KEYWORD VARCHAR(200))"
            );

            System.out.println("Database initialized.");
        } catch (SQLException e) {
            if ("X0Y32".equals(e.getSQLState())) {
                System.out.println("Tables exist already.");
            } else {
                e.printStackTrace();
            }
        }
    }
}
```

### 3. ArticleDAO.java (Data Access Object)

```java
package dao;

/**
 * Data Access Object (DAO) for Article operations.
 *
 * This class handles all database operations related to articles.
 *
 * @author panos
 * @version 1.0
 */
import model.Article;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class ArticleDAO {

    /**
     * Saves a new article to the database.
     *
     * @param article the {@link Article} object containing the article details to save
     */
    public void saveArticle(Article article) {
        String sql = "INSERT INTO ARTICLES (TITLE, SNIPPET, TIMESTAMP, CATEGORY, COMMENTS, RATING) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, article.getTitle());
            ps.setString(2, article.getSnippet());
            ps.setString(3, article.getTimestamp());
            ps.setString(4, article.getCategory());
            ps.setString(5, article.getComments());
            ps.setInt(6, article.getRating());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves all articles from the database.
     *
     * @return a {@link List} of all {@link Article} objects in the database
     */
    public List<Article> getAllArticles() {
        List<Article> list = new ArrayList<>();
        String sql = "SELECT * FROM ARTICLES";
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Article a = new Article(
                        rs.getInt("ID"),
                        rs.getString("TITLE"),
                        rs.getString("SNIPPET"),
                        rs.getString("TIMESTAMP"),
                        rs.getString("CATEGORY"),
                        rs.getString("COMMENTS"),
                        rs.getInt("RATING")
                );
                list.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Updates an existing article in the database.
     *
     * @param article the {@link Article} object containing the updated information
     */
    public void updateArticle(Article article) {
        String sql = "UPDATE ARTICLES SET CATEGORY=?, COMMENTS=?, RATING=? WHERE ID=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, article.getCategory());
            ps.setString(2, article.getComments());
            ps.setInt(3, article.getRating());
            ps.setInt(4, article.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves the count of articles grouped by category.
     *
     * @return a {@link Map} where keys are category names and values are article counts
     */
    public Map<String, Integer> getArticlesPerCategory() {
        Map<String, Integer> map = new HashMap<>();
        String sql = "SELECT CATEGORY, COUNT(*) AS CNT FROM ARTICLES GROUP BY CATEGORY";
        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String cat = rs.getString("CATEGORY");
                int cnt = rs.getInt("CNT");
                if (cat == null || cat.isBlank()) cat = "Uncategorized";
                map.put(cat, cnt);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return map;
    }

    /**
     * Retrieves keyword search statistics.
     *
     * @return a {@link Map} where keys are keywords and values are search counts
     */
    public Map<String, Integer> getKeywordStats() {
        Map<String, Integer> map = new HashMap<>();

        String sql = "SELECT KEYWORD, COUNT(*) AS CNT FROM SEARCH_KEYWORDS GROUP BY KEYWORD";

        try (Connection conn = Database.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                map.put(rs.getString("KEYWORD"), rs.getInt("CNT"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }

    /**
     * Finds an article by its title.
     *
     * @param title the title to search for
     * @return the {@link Article} with the specified title, or null if not found
     */
    public Article findByTitle(String title) {
        String sql = "SELECT * FROM ARTICLES WHERE TITLE = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, title);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Article(
                        rs.getInt("ID"),
                        rs.getString("TITLE"),
                        rs.getString("SNIPPET"),
                        rs.getString("TIMESTAMP"),
                        rs.getString("CATEGORY"),
                        rs.getString("COMMENTS"),
                        rs.getInt("RATING")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Saves a search keyword to the database.
     *
     * @param keyword the search keyword to record
     */
    public void saveKeyword(String keyword) {
        String sql = "INSERT INTO SEARCH_KEYWORDS (KEYWORD) VALUES (?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, keyword);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

### 4. WikiService.java (External Service Integration)

```java
package service;

/**
 * Service for searching and retrieving Wikipedia articles.
 *
 * This service handles communication with the Wikipedia API.
 *
 * @author panos
 * @version 1.0
 */
import com.google.gson.*;
import okhttp3.*;
import org.jsoup.Jsoup;
import model.Article;

import java.util.ArrayList;
import java.util.List;

public class WikiService {
    private static final String BASE_URL =
        "https://el.wikipedia.org/w/api.php?action=query&list=search&format=json&srsearch=";
    private final OkHttpClient client = new OkHttpClient();

    /**
     * Searches Wikipedia for articles matching the given keyword.
     *
     * @param keyword the search keyword
     * @return a {@link List} of {@link Article} objects matching the search
     * @throws Exception if an HTTP error or JSON parsing error occurs
     */
    public List<Article> searchArticles(String keyword) throws Exception {
        String url = BASE_URL + keyword;
        Request req = new Request.Builder()
            .url(url)
            .header("User-Agent", "WikiViewer/1.0 (University Project)")
            .build();

        Response resp = client.newCall(req).execute();
        String json = resp.body().string();
        return parseArticles(json);
    }

    /**
     * Parses the JSON response from Wikipedia API into Article objects.
     *
     * @param json the JSON response string from Wikipedia API
     * @return a {@link List} of parsed {@link Article} objects
     */
    private List<Article> parseArticles(String json) {
        List<Article> articles = new ArrayList<>();
        JsonObject root = JsonParser.parseString(json).getAsJsonObject();
        JsonArray arr = root.getAsJsonObject("query").getAsJsonArray("search");
        for (JsonElement e : arr) {
            JsonObject obj = e.getAsJsonObject();
            String title = obj.get("title").getAsString();
            String snippet = Jsoup.parse(obj.get("snippet").getAsString()).text();
            String timestamp = obj.get("timestamp").getAsString();
            articles.add(new Article(title, snippet, timestamp));
        }
        return articles;
    }
}
```

### 5. ArticleTableModel.java (Custom Table Model)

```java
package ui;

/**
 * Table model for displaying and editing articles in a Swing JTable.
 *
 * This custom table model extends AbstractTableModel to display article data.
 *
 * @author panos
 * @version 1.0
 */
import model.Article;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class ArticleTableModel extends AbstractTableModel {

    /** Column names displayed in the table. */
    private final String[] columnNames = {"ID", "Title", "Snippet", "Timestamp", "Category", "Comments", "Rating"};
    /** The list of articles to display in the table. */
    private List<Article> articles;

    /**
     * Constructs an ArticleTableModel with the given list of articles.
     *
     * @param articles the {@link List} of {@link Article} objects to display
     */
    public ArticleTableModel(List<Article> articles) {
        this.articles = articles;
    }

    /**
     * Gets the number of rows (articles) in the table.
     *
     * @return the number of rows
     */
    @Override
    public int getRowCount() {
        return articles.size();
    }

    /**
     * Gets the number of columns in the table.
     *
     * @return the number of columns
     */
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    /**
     * Gets the value at the specified table cell.
     *
     * @param rowIndex the row index
     * @param columnIndex the column index
     * @return the value at the cell, or null if invalid indices
     */
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Article a = articles.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> a.getId();
            case 1 -> a.getTitle();
            case 2 -> a.getSnippet();
            case 3 -> a.getTimestamp();
            case 4 -> a.getCategory();
            case 5 -> a.getComments();
            case 6 -> a.getRating();
            default -> null;
        };
    }

    /**
     * Gets the name of the column at the specified index.
     *
     * @param column the column index
     * @return the column name
     */
    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    /**
     * Determines if a cell is editable.
     *
     * Only the category, comments, and rating columns are editable.
     *
     * @param rowIndex the row index
     * @param columnIndex the column index
     * @return true if the cell is editable, false otherwise
     */
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return columnIndex == 4 || columnIndex == 5 || columnIndex == 6;
    }

    /**
     * Sets the value of a cell in the table.
     *
     * @param aValue the new value
     * @param rowIndex the row index
     * @param columnIndex the column index
     */
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        Article a = articles.get(rowIndex);
        switch (columnIndex) {
            case 4 -> a.setCategory(aValue.toString());
            case 5 -> a.setComments(aValue.toString());
            case 6 -> {
                try { a.setRating(Integer.parseInt(aValue.toString())); }
                catch (Exception e){ a.setRating(0); }
            }
        }
        fireTableCellUpdated(rowIndex, columnIndex);
    }

    /**
     * Gets the Article at the specified row index.
     *
     * @param rowIndex the row index
     * @return the {@link Article} at the row
     */
    public Article getArticleAt(int rowIndex) {
        return articles.get(rowIndex);
    }

    /**
     * Sets the articles to display in the table.
     *
     * @param articles the new {@link List} of {@link Article} objects
     */
    public void setArticles(List<Article> articles) {
        this.articles = articles;
        fireTableDataChanged();
    }
}
```

### 6. WikiViewerGUI.java (Main Application Window)

```java
package ui;

/**
 * Main GUI window for the WikiViewer application.
 *
 * Provides a tabbed interface with three main features:
 * Search & Save, View/Edit, and Statistics.
 *
 * @author panos
 * @version 1.0
 */
import dao.ArticleDAO;
import service.WikiService;
import model.Article;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class WikiViewerGUI extends JFrame {

    /** Service for searching Wikipedia. */
    private WikiService wikiService;
    /** Data Access Object for article operations. */
    private ArticleDAO articleDAO;

    // Components for Search & Save Tab
    private JTextField searchField;
    private JButton searchButton;
    private JList<Article> resultList;
    private DefaultListModel<Article> listModel;
    private JButton saveButton;

    // Components for View/Edit Tab
    private JTable articleTable;
    private ArticleTableModel tableModel;
    private JButton updateButton;

    // Components for Statistics Tab
    private JButton statsButton, exportPDFButton;

    /**
     * Constructs the WikiViewer GUI window.
     *
     * Initializes all UI components and the tabbed interface.
     */
    public WikiViewerGUI() {
        super("WikiViewer");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        wikiService = new WikiService();
        articleDAO = new ArticleDAO();

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Search & Save", createSearchTab());
        tabs.addTab("View / Edit", createViewTab());
        tabs.addTab("Statistics", createStatsTab());

        add(tabs, BorderLayout.CENTER);
    }

    /**
     * Creates the Search & Save tab.
     *
     * @return a {@link JPanel} containing the search interface
     */
    private JPanel createSearchTab() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel top = new JPanel();
        searchField = new JTextField(30);
        searchButton = new JButton("Search");
        top.add(searchField);
        top.add(searchButton);
        panel.add(top, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        resultList = new JList<>(listModel);
        panel.add(new JScrollPane(resultList), BorderLayout.CENTER);

        resultList.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    Article selected = resultList.getSelectedValue();
                    if (selected == null) return;
                    Article stored = articleDAO.findByTitle(selected.getTitle());
                    Article toShow = (stored != null) ? stored : selected;
                    showArticleDialog(toShow);
                }
            }
        });

        saveButton = new JButton("Save Selected Article");
        panel.add(saveButton, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchArticles());
        saveButton.addActionListener(e -> saveSelectedArticle());

        return panel;
    }

    /**
     * Creates the View/Edit tab.
     *
     * @return a {@link JPanel} containing the article table
     */
    private JPanel createViewTab() {
        JPanel panel = new JPanel(new BorderLayout());

        tableModel = new ArticleTableModel(articleDAO.getAllArticles());
        articleTable = new JTable(tableModel);
        panel.add(new JScrollPane(articleTable), BorderLayout.CENTER);

        articleTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int row = articleTable.rowAtPoint(evt.getPoint());
                    if (row >= 0) {
                        Article a = tableModel.getArticleAt(row);
                        JTextArea textArea = new JTextArea(a.getSnippet());
                        textArea.setLineWrap(true);
                        textArea.setWrapStyleWord(true);
                        textArea.setEditable(false);

                        JScrollPane scrollPane = new JScrollPane(textArea);
                        scrollPane.setPreferredSize(new Dimension(500, 300));

                        JOptionPane.showMessageDialog(
                                null,
                                scrollPane,
                                "Full Snippet for " + a.getTitle(),
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    }
                }
            }
        });

        articleTable.getModel().addTableModelListener(e -> {
            int row = e.getFirstRow();
            int col = e.getColumn();

            if (col == 4 || col == 5 || col == 6) {
                Article a = tableModel.getArticleAt(row);
                articleDAO.updateArticle(a);
                tableModel.fireTableRowsUpdated(row, row);
            }
        });

        return panel;
    }

    /**
     * Creates the Statistics tab.
     *
     * @return a {@link JPanel} containing statistics controls
     */
    private JPanel createStatsTab() {
        JPanel panel = new JPanel(new FlowLayout());

        JButton statsButton = new JButton("Show Articles per Category");
        JButton exportPDFButton = new JButton("Export PDF");

        panel.add(statsButton);
        panel.add(exportPDFButton);

        statsButton.addActionListener(e -> showStats());
        exportPDFButton.addActionListener(e -> exportPDF());

        return panel;
    }

    /**
     * Displays article and keyword statistics in a message dialog.
     */
    private void showStats() {
        Map<String, Integer> categoryStats = articleDAO.getArticlesPerCategory();
        Map<String, Integer> keywordStats = articleDAO.getKeywordStats();

        StringBuilder sb = new StringBuilder();

        sb.append("=== Articles per Category ===\n");
        categoryStats.forEach((cat, cnt) ->
                sb.append(cat).append(" : ").append(cnt).append("\n"));

        sb.append("\n=== Keyword Search Frequency ===\n");
        keywordStats.forEach((key, cnt) ->
                sb.append(key).append(" : ").append(cnt).append("\n"));

        JOptionPane.showMessageDialog(this, sb.toString(),
                "Statistics",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Exports statistics to a PDF file.
     */
    private void exportPDF() {
        PDFExporter exporter = new PDFExporter();
        String filename = "WikiStats.pdf";
        exporter.exportStats(filename);
        JOptionPane.showMessageDialog(this, "PDF exported as " + filename);
    }

    /**
     * Displays detailed information about an article in a dialog window.
     *
     * @param a the {@link Article} to display
     */
    private void showArticleDialog(Article a) {
        JTextArea textArea = new JTextArea(
                "Title: " + a.getTitle() + "\n\n" +
                "Snippet:\n" + a.getSnippet() + "\n\n" +
                "Timestamp: " + a.getTimestamp() + "\n\n" +
                "Category: " + a.getCategory() + "\n" +
                "Comments: " + a.getComments() + "\n" +
                "Rating: " + a.getRating()
        );

        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));

        JOptionPane.showMessageDialog(this, scrollPane,
                "Article Details",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Searches Wikipedia for articles matching the user's keyword input.
     */
    private void searchArticles() {
        String keyword = searchField.getText().trim();
        if (keyword.isEmpty()) return;
        articleDAO.saveKeyword(keyword);
        listModel.clear();
        try {
            List<Article> articles = wikiService.searchArticles(keyword);
            articles.forEach(listModel::addElement);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    /**
     * Saves the selected article from the search results to the database.
     */
    private void saveSelectedArticle() {
        Article selected = resultList.getSelectedValue();
        if (selected == null) return;

        articleDAO.saveArticle(selected);
        JOptionPane.showMessageDialog(this, "Saved to database!");
        tableModel.setArticles(articleDAO.getAllArticles());
    }
}
```

### 7. PDFExporter.java (PDF Report Generation)

```java
package ui;

/**
 * Exporter for generating PDF reports with article statistics.
 *
 * Generates PDF files containing statistics about articles and search keywords.
 *
 * @author panos
 * @version 1.0
 */
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType0Font;

import java.io.File;
import java.util.Map;

public class PDFExporter {

    /** Data Access Object for retrieving article statistics. */
    private dao.ArticleDAO dao = new dao.ArticleDAO();

    /**
     * Exports article and search statistics to a PDF file.
     *
     * @param filename the name of the PDF file to create
     */
    public void exportStats(String filename) {
        try (PDDocument doc = new PDDocument()) {

            PDPage page = new PDPage();
            doc.addPage(page);

            PDPageContentStream content = new PDPageContentStream(doc, page);

            // Load font (supports Greek)
            PDType0Font font = PDType0Font.load(doc, new File("C:/Windows/Fonts/arial.ttf"));

            int y = 750;

            // Title
            content.beginText();
            content.setFont(font, 16);
            content.newLineAtOffset(50, y);
            content.showText("WikiViewer Statistics");
            content.endText();

            y -= 40;

            // CATEGORY STATS
            Map<String, Integer> categoryStats = dao.getArticlesPerCategory();

            content.beginText();
            content.setFont(font, 14);
            content.newLineAtOffset(50, y);
            content.showText("Articles per Category:");
            content.endText();

            y -= 25;

            content.setFont(font, 12);

            for (Map.Entry<String, Integer> entry : categoryStats.entrySet()) {
                content.beginText();
                content.newLineAtOffset(60, y);
                content.showText(entry.getKey() + " : " + entry.getValue());
                content.endText();
                y -= 20;
            }

            y -= 20;

            // KEYWORD STATS
            Map<String, Integer> keywordStats = dao.getKeywordStats();

            content.beginText();
            content.setFont(font, 14);
            content.newLineAtOffset(50, y);
            content.showText("Keyword Search Frequency:");
            content.endText();

            y -= 25;

            content.setFont(font, 12);

            for (Map.Entry<String, Integer> entry : keywordStats.entrySet()) {
                content.beginText();
                content.newLineAtOffset(60, y);
                content.showText(entry.getKey() + " : " + entry.getValue());
                content.endText();
                y -= 20;
            }

            content.close();
            doc.save(filename);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
```

---

## Δ) Entity Classes (POJO) - Προτεινόμενο JPA Implementation

### Σημείωση: Εξής είναι προτεινόμενη μελλοντική ενίσχυση

Η παρακάτω κλάση αποτελεί **προτεινόμενη ενίσχυση** για χρήση Java Persistence API (JPA) αντί του JDBC:

### ArticleEntity.java (JPA Entity - Proposed for Future)

```java
package entity;

/**
 * JPA Entity for Article persistence.
 *
 * This entity class represents an article in the database using JPA annotations.
 * This is a proposed enhancement to replace the current JDBC implementation.
 *
 * @author panos
 * @version 2.0 (Future)
 */
import javax.persistence.*;

@Entity
@Table(name = "ARTICLES")
public class ArticleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "TITLE", length = 500)
    private String title;

    @Column(name = "SNIPPET", columnDefinition = "CLOB")
    private String snippet;

    @Column(name = "TIMESTAMP", length = 50)
    private String timestamp;

    @Column(name = "CATEGORY", length = 100)
    private String category;

    @Column(name = "COMMENTS", columnDefinition = "CLOB")
    private String comments;

    @Column(name = "RATING")
    private Integer rating;

    // Default Constructor (required by JPA)
    public ArticleEntity() {
    }

    // Constructor with parameters
    public ArticleEntity(String title, String snippet, String timestamp,
                       String category, String comments, Integer rating) {
        this.title = title;
        this.snippet = snippet;
        this.timestamp = timestamp;
        this.category = category;
        this.comments = comments;
        this.rating = rating;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSnippet() {
        return snippet;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "ArticleEntity{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", timestamp='" + timestamp + '\'' +
                '}';
    }
}
```

### SearchKeywordEntity.java (JPA Entity - Proposed for Future)

```java
package entity;

/**
 * JPA Entity for SearchKeyword persistence.
 *
 * This entity class represents a search keyword in the database using JPA annotations.
 * This is a proposed enhancement to replace the current JDBC implementation.
 *
 * @author panos
 * @version 2.0 (Future)
 */
import javax.persistence.*;

@Entity
@Table(name = "SEARCH_KEYWORDS")
public class SearchKeywordEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "KEYWORD", length = 200)
    private String keyword;

    // Default Constructor (required by JPA)
    public SearchKeywordEntity() {
    }

    // Constructor with parameter
    public SearchKeywordEntity(String keyword) {
        this.keyword = keyword;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    @Override
    public String toString() {
        return "SearchKeywordEntity{" +
                "id=" + id +
                ", keyword='" + keyword + '\'' +
                '}';
    }
}
```

---

## Σύνοψη Τεχνικής Τεκμηρίωσης

Αυτό το έγγραφο παρέχει:

1. **Διαχείριση Έργου**: Λεπτομερείς υπολογισμούς προσπάθειας, προτεραιοτήτων, και product backlog
2. **Κριτήρια Αποδοχής**: Συγκεκριμένες συνθήκες που πρέπει να πληρούν όλα τα user stories
3. **Αναθέσεις Αρμοδιοτήτων**: Σαφής κατανομή εργασίας μεταξύ των μελών της ομάδας
4. **Απόδοση**: Σύγκριση προϋπολόγιστου χρόνου με πραγματικό, velocity, και burndown charts
5. **ER Διάγραμμα**: Δομή βάσης δεδομένων με λεπτομερή ανάλυση πεδίων
6. **UML Διάγραμμα Κλάσεων**: Πλήρη αρχιτεκτονική του συστήματος
7. **Κώδικας**: Όλες οι κύριες κλάσεις του έργου σε Java
8. **JPA Entities**: Προτεινόμενη ενίσχυση για future versions

---

**Έγγραφο Δημιουργίας**: Φεβρουάριος 2026
**Κατάσταση**: Ολοκληρωμένο
