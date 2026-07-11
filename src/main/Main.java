mport javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;


        JFrame frame = new JFrame("Surprise Box");
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        
        JButton button = new JButton("Click for a Surprise");

        button.addActionListener() 
            try {
                URI link = new URI("https://www.youtube.com/watch?v=dQw4w9WgXcQ");
                Desktop.getDesktop().browse(link);
            }
        }

   
    
}
