

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import java.util.List;

public class LibraryGUI extends JFrame {
    private Management manage;
    private JTextArea outputBox;
    private JTextField headerInput, titleInput, authorInput, ratingInput;
    private JButton fileButton;

    public LibraryGUI() {
        manage = new Management();
        setTitle("Library Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(0, 2, 10, 10));
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                
        JLabel titleLabel = new JLabel("Library Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerInput = new JTextField();
        headerInput.setVisible(false);
        controlPanel.add(titleLabel);
        controlPanel.add(headerInput);

        controlPanel.add(new JLabel("Title:"));
        titleInput = new JTextField();
        controlPanel.add(titleInput);

        controlPanel.add(new JLabel("Author:"));
        authorInput = new JTextField();
        controlPanel.add(authorInput);
        
        
        controlPanel.add(new JLabel("Rating (1-5):"));
        ratingInput = new JTextField();
        controlPanel.add(ratingInput);

        JButton addButton = new JButton("Add Book");
        addButton.addActionListener(e -> addBook());
        controlPanel.add(addButton);

        JButton searchButton = new JButton("Search Book");
        searchButton.addActionListener(e -> searchBook());
        controlPanel.add(searchButton);

        JButton setToReadButton = new JButton("Set to Read");
        setToReadButton.addActionListener(e -> setToRead());
        controlPanel.add(setToReadButton);

        JButton rateButton = new JButton("Rate Book");
        rateButton.addActionListener(e -> rateBook());
        controlPanel.add(rateButton);

        JButton getBooksButton = new JButton("Get Books");
        getBooksButton.addActionListener(e -> getBooks());
        controlPanel.add(getBooksButton);

        JButton suggestReadButton = new JButton("Suggest Read");
        suggestReadButton.addActionListener(e -> suggestRead());
        controlPanel.add(suggestReadButton);

        JButton addBooksButton = new JButton("Add Books from File");
        addBooksButton.addActionListener(e -> addBooksFromFile());
        controlPanel.add(addBooksButton);

       
        add(controlPanel, BorderLayout.NORTH);
        
        
        outputBox = new JTextArea();
        outputBox.setEditable(false);
        add(new JScrollPane(outputBox), BorderLayout.CENTER);
        
    }

    private void addBook() {
        String title = titleInput.getText().trim();
        String author = authorInput.getText().trim();
        if (!title.isEmpty() && !author.isEmpty()) {
            manage.addBook(title, author);
            outputBox.setText("The book has been added!\n");
            clearFields();
        }else{
            if (title.isEmpty()){
                outputBox.setText("Title of the book should not be empty!\n");
            }else if(author.isEmpty()){
                outputBox.setText("Author of the book should not be empty!\n");
            }
            
        }
        
    }

    private void searchBook() {
        List<Book> foundBook = new ArrayList<>();
        String title = titleInput.getText().trim().toLowerCase();
        String author = authorInput.getText().trim().toLowerCase();
        String rating = ratingInput.getText().trim();
        
        int choice = JOptionPane.showOptionDialog(this, "Choose option", "Select Category For Search",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, 
                new String[]{"Books By Title", "Books By Author", "Books By Rating"}, null);
        
        
        if (choice == 0) {
            if (!title.isEmpty()) {
                foundBook = manage.searchTitle(title);
            } 
            else{
                outputBox.setText("Title Field Should Not Be Empty!");
                return;
            }
        } else if (choice == 1) {
            if (!author.isEmpty()) {
                foundBook = manage.searchAuthor(author);
            } 
            else{
                outputBox.setText("Author Field Should Not Be Empty!");
                return;
            }
        } else {
            if (!rating.isEmpty()) {
                foundBook = manage.searchRating(Integer.parseInt(rating));
            }
            else{
                outputBox.setText("Rating Field Should Not Be Empty!");
                return;
            }
        }

        StringBuilder result = new StringBuilder();
        if (!foundBook.isEmpty()) {
            for (Book book : foundBook) {
                result.append(book.toString()).append("\n");
            }
        }        
        else {
            result.append("No books found.\n"); 
        }
        
        outputBox.setText(result.toString());
        clearFields();
    }

    private void setToRead() {
        String title = titleInput.getText().trim().toLowerCase();
        String author = authorInput.getText().trim().toLowerCase();
        int status = manage.setToRead(title, author);
        if (status == 1) {
            outputBox.setText("The book has been marked as read!\n");
        } else {
            outputBox.setText("Book not found!");
        }
        clearFields();
    }

    private void rateBook() {
        String title = titleInput.getText().trim().toLowerCase();
        String author = authorInput.getText().trim().toLowerCase();

        Book book = manage.rate(title, author);
        if (book != null) {
            String ratingInput = JOptionPane.showInputDialog(this, "Enter rating (1-5):", "Rate Book", JOptionPane.QUESTION_MESSAGE);

            if (ratingInput != null) {
                try {
                    int rating = Integer.parseInt(ratingInput);
                    if (rating >= 1 && rating <= 5) {
                        book.setRating(rating);
                        outputBox.setText("Book rating updated to " + rating + "!");
                    } else {
                        JOptionPane.showMessageDialog(this, "Rating must be between 1 and 5.", "Invalid Rating", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid number between 1 and 5.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            outputBox.setText("Book not found!");
        }
        clearFields();
    }

    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filename = fileChooser.getSelectedFile().getAbsolutePath();
            manage.addBooks(filename);
            outputBox.setText("Books added successfully from file: " + filename);
        }
    }

    private void getBooks() {
        String title = titleInput.getText().trim();
        String author = authorInput.getText().trim();
        List<Book> books;

        
        int choice = JOptionPane.showOptionDialog(this, "Choose option", "Select Book Type",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE, null, 
                new String[]{"Books By Title", "Books By Author", "Read Books", "Unread Books"}, null);

        if (choice == 0) {
            books = manage.getBookTitle();
        } else if (choice == 1) {
            books = manage.getBookAuthor();
        } else if (choice == 2) {
            books = manage.getBookRead();
        } else {
            books = manage.getBookUnread();
        }
        

        StringBuilder result = new StringBuilder();
        
        if (!books.isEmpty()) { 
            for (Book book : books) {
                result.append(book.toString()).append("\n");
            }
        } else {
            result.append("No books found.");
        }
        outputBox.setText(result.toString());
        clearFields();
    }

    private void suggestRead() {
        Book suggestedBook = manage.suggestRead();
        if (suggestedBook != null) {
            outputBox.setText("Suggested book:\n" + suggestedBook.toString());
        } else {
            outputBox.setText("All books have been read!");
        }
    }

    private void addBooksFromFile() {
        selectFile();
    }

    private void clearFields() {
        titleInput.setText("");
        authorInput.setText("");
        ratingInput.setText("");
    }

    public static void main(String[] args) {
            LibraryGUI gui = new LibraryGUI();
            gui.setVisible(true);
    }
}
