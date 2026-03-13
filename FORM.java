import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;

class LetterLimit extends PlainDocument {
    int limit;

    LetterLimit(int limit) {
        this.limit = limit;
    }

    public void insertString(int offset, String str, AttributeSet attr) throws BadLocationException {

        if (str == null) return;

        // allow letters only
        if (!str.matches("[a-zA-Z]+")) {
            return;
        }

        // limit characters to 10
        if ((getLength() + str.length()) <= limit) {
            super.insertString(offset, str, attr);
        }
    }
}

public class FORM {

    public static void main(String[] args) {

        JFrame frame = new JFrame("REGISTRATION FORM ");
        frame.setSize(480,360);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Background image
        ImageIcon img = new ImageIcon("kenzo.jpg");
        JLabel background = new JLabel(img);
        background.setLayout(new BorderLayout());
        frame.setContentPane(background);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(440,430));

        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE,10));

        // First Name
        JLabel fnameLabel = new JLabel("First Name:");
        fnameLabel.setForeground(Color.WHITE);
        fnameLabel.setBounds(30,30,100,25);

        JTextField fname = new JTextField();
        fname.setBounds(140,30,200,25);
        fname.setDocument(new LetterLimit(10));

        // Last Name
        JLabel lnameLabel = new JLabel("Last Name:");
        lnameLabel.setForeground(Color.WHITE);
        lnameLabel.setBounds(30,70,100,25);

        JTextField lname = new JTextField();
        lname.setBounds(140,70,200,25);
        lname.setDocument(new LetterLimit(10));

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setForeground(Color.WHITE);
        genderLabel.setBounds(30,110,100,25);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(140,110,70,25);
        male.setOpaque(false);
        male.setForeground(Color.WHITE);

        JRadioButton female = new JRadioButton("Female");
        female.setBounds(220,110,90,25);
        female.setOpaque(false);
        female.setForeground(Color.WHITE);

        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);

        // Language
        JLabel langLabel = new JLabel("Language:");
        langLabel.setForeground(Color.WHITE);
        langLabel.setBounds(30,150,100,25);

        JCheckBox english = new JCheckBox("English");
        english.setBounds(140,150,80,25);
        english.setOpaque(false);
        english.setForeground(Color.WHITE);

        JCheckBox french = new JCheckBox("French");
        french.setBounds(220,150,80,25);
        french.setOpaque(false);
        french.setForeground(Color.WHITE);

        // Country
        JLabel countryLabel = new JLabel("Country:");
        countryLabel.setForeground(Color.WHITE);
        countryLabel.setBounds(30,190,100,25);

        String countries[]={"Rwanda","Kenya","Uganda"};
        JComboBox<String> country = new JComboBox<>(countries);
        country.setBounds(140,190,200,25);

        // Comment
        JLabel commentLabel = new JLabel("Comment:");
        commentLabel.setForeground(Color.WHITE);
        commentLabel.setBounds(30,230,100,25);

        JTextArea comment = new JTextArea();
        JScrollPane commentScroll = new JScrollPane(comment);
        commentScroll.setBounds(140,230,200,60);

        // Buttons
        JButton submit = new JButton("Submit");
        submit.setBounds(140,310,90,30);
        submit.setBackground(new Color(0,180,0));
        submit.setForeground(Color.WHITE);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(250,310,90,30);
        cancel.setBackground(new Color(200,0,0));
        cancel.setForeground(Color.WHITE);

        cancel.addActionListener(e -> System.exit(0));

        // Add components
        panel.add(fnameLabel);
        panel.add(fname);
        panel.add(lnameLabel);
        panel.add(lname);
        panel.add(genderLabel);
        panel.add(male);
        panel.add(female);
        panel.add(langLabel);
        panel.add(english);
        panel.add(french);
        panel.add(countryLabel);
        panel.add(country);
        panel.add(commentLabel);
        panel.add(commentScroll);
        panel.add(submit);
        panel.add(cancel);

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);

        background.add(scrollPane);

        frame.setVisible(true);
    }
}