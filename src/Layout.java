import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Flow;
import javax.swing.*;
import javax.swing.border.Border;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class Layout implements ActionListener {
    private JFrame mainFrame;
    private JLabel statusLabel;
    private JPanel controlPanel;
    private JLabel inputLable;
    private JLabel specLable;
    private JPanel top;
    private JPanel middle;
    private JPanel bottom;
    private JMenuItem cut, copy, paste, selectAll;
    private JTextArea linkOutput; //typing area
    private JTextArea specify;
    private JTextArea input;
    private int WIDTH = 800;
    private int HEIGHT = 700;
    private String inputlink;
    private boolean isRunning;
    private JScrollPane scrollP; // Stack overflow


    public Layout() {

        isRunning = true;
        prepareGUI();
    }

    public static void main(String[] args) {
        Layout swingControlDemo = new Layout();
        swingControlDemo.showEventDemo();
    }

    private void prepareGUI() {
        mainFrame = new JFrame("Java SWING Examples");
        mainFrame.setSize(WIDTH, HEIGHT);
        mainFrame.setLayout(new BorderLayout());
        //making new panels
        top = new JPanel();
        middle = new JPanel();
        bottom = new JPanel();

        top.setPreferredSize(new Dimension(200, 233));
        top.setBackground(Color.BLACK);
        //https://stackoverflow.com/questions/10148421/jpanel-setbackgroundcolor-black-does-nothing
        //https://coderanch.com/t/731563/java/change-JPanel-background-color-objects
        mainFrame.add(top, BorderLayout.PAGE_START);
        middle.setPreferredSize(new Dimension(200, 233));
        middle.setBackground(Color.BLUE);
        mainFrame.add(middle, BorderLayout.CENTER);
        bottom.setPreferredSize(new Dimension(200, 233));
        bottom.setBackground(Color.RED);
        mainFrame.add(bottom, BorderLayout.PAGE_END);
        System.out.println("Made panels");

        // inside panels

        //output
        bottom.setLayout(new FlowLayout(FlowLayout.CENTER));
        System.out.println("Set Flow to bottom");
        linkOutput = new JTextArea(); // area that you can type in
        linkOutput.setBounds(50, 10, WIDTH - 200, HEIGHT - 233);
        System.out.println("made size");
        linkOutput.setEditable(false);

        scrollP = new JScrollPane(linkOutput);
        System.out.println("set editable");
        bottom.add(linkOutput);
        bottom.add(scrollP);
        System.out.println("added");


        //input
        statusLabel = new JLabel("", JLabel.CENTER);
        statusLabel.setSize(350, 100);
        inputLable = new JLabel("Input:");
        inputLable.setSize(350, 100);
        top.add(inputLable);


        top.setLayout(new FlowLayout(FlowLayout.CENTER));
        input = new JTextArea();
        input.setBounds(50, 100, WIDTH - 100, HEIGHT - 50);
        input.append("                  ");
        top.add(input);

        specLable = new JLabel("", JLabel.CENTER);
        specLable.setSize(350, 100);
        specLable = new JLabel("Input:");
        specLable.setSize(350, 100);
        middle.add(specLable);

        middle.setLayout(new FlowLayout((FlowLayout.CENTER)));
        specify = new JTextArea();
        specify.setBounds(50, 100, WIDTH - 100, HEIGHT - 50);
        specify.append("          ");
        middle.add(specify);


        mainFrame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent windowEvent) {
                System.exit(0);
            }
        });
        //     controlPanel = new JPanel(); // panel is an invisiable area put on the mainframe for a specific purposes
        //     controlPanel.setLayout(new FlowLayout()); //set the layout of the pannel - Flow small + in middle

        // BorderLayout - 5 zones (N,S,E,W,Center)

        //put things in order - order matters


        //mainFrame.add(statusLabel);
        // mainFrame.add(controlPanel);
        //  mainFrame.add(sp);
        // mainFrame.add(ta);//add typing area


        mainFrame.setVisible(true);


    }

    private void showEventDemo() {


        JButton submitButton = new JButton("Submit");
        JButton SpecButton = new JButton("Specify");
        //       JButton allCapsButton = new JButton("All Caps");

        submitButton.setActionCommand(inputlink);
        SpecButton.setActionCommand(inputlink);

        submitButton.addActionListener(new ButtonClickListener());
        SpecButton.addActionListener(new ButtonClickListener());
        //       allCapsButton.addActionListener(new ButtonClickListener());

//
//        controlPanel.add(inputLable);
//        controlPanel.add(input);
//
//
//
//
        top.add(submitButton);
        middle.add(SpecButton);
//        controlPanel.add(allCapsButton);

        top.setVisible(true); // every time a change happens
        bottom.setVisible(true);
        middle.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cut)
            linkOutput.cut();
        if (e.getSource() == paste)
            linkOutput.paste();
        if (e.getSource() == copy)
            linkOutput.copy();
        if (e.getSource() == selectAll)
            linkOutput.selectAll();
    }

    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();


            if (command.equals("All Caps")) {
                statusLabel.setText("Ok Button clicked.");
                linkOutput.append(inputlink.toUpperCase() + "\n");

            } else if (command.equals("Submit")) {

                inputlink = input.getText();
                try {
                    URL url = new URL(inputlink); // the website it is pulling from
                    URLConnection urlc = url.openConnection(); // connects to itnernet
                    urlc.setRequestProperty("User-Agent", "Mozilla 5.0 (Windows; U; " + "Windows NT 5.1; en-US; rv:1.8.0.11) ");

                    BufferedReader reader = new BufferedReader( //reads the internet
                            new InputStreamReader(urlc.getInputStream())
                    );
                    String line; // new string thats reading each line
                    System.out.println(input); // word scanning for
                    while ((line = reader.readLine()) != null) { // while there is a line

                        while (line.contains("href=")) { // trying to loop for many links in one line
                            // System.out.println(line); // reads full line if contains href  //todo: turn this off once finished
                            line.indexOf("href="); // start the substring here
                            String startIndex = line.substring(line.indexOf("href") + 6);// read line by line
                            //     System.out.println();


                            //  System.out.println("\n" +startIndex);  // - nearly quarters number of links

                            //todo: get rid of html after link
                            int endIndex = startIndex.indexOf('"'); // all links end with "
                            //   System.out.println(endIndex); // same  as line above
                            String link2 = startIndex.substring(0, endIndex); // new substring for each linke
                            line = line.substring(line.indexOf("href") + 1);
                            inputlink = line;
                            linkOutput.append(inputlink.trim() + "\n"); //stack overflow


                        }


                    }// try
                } catch (Exception ex) {

                    // explains to the user the issue
                    System.out.println(ex);
                }
            }

                 else{
                    linkOutput.selectAll();
                    linkOutput.replaceSelection("");
                    input.selectAll();
                    input.replaceSelection("                  ");

                }


        }
    }
}