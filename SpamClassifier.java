import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.time.LocalDateTime;

public class SpamClassifier extends Frame implements ActionListener {

    Label title, inputLabel, resultLabel, scoreLabel;
    Label typeLabel, lengthLabel, timeLabel;
    TextArea messageArea, outputArea;

    Button checkBtn, clearBtn, historyBtn, statsBtn, exitBtn;

    ArrayList<String> history = new ArrayList<>();

    String[] spamWords = {
        "free","win","winner","offer","lottery",
        "prize","cash","money","urgent","click",
        "claim","gift","bonus","discount","reward",
        "loan","credit","selected","exclusive",
        "limited","subscribe","buy now","cheap",
        "earn","deal","promo","voucher",
        "congratulations","investment","guaranteed"
    };

    int spamCount = 0;
    int safeCount = 0;

    public SpamClassifier() {

        setTitle("Spam Email / SMS Classifier");
        setSize(750,650);
        setLayout(null);

        title = new Label("SPAM EMAIL / SMS CLASSIFIER");
        title.setBounds(230,40,250,30);
        add(title);

        inputLabel = new Label("Enter Email or SMS");
        inputLabel.setBounds(40,80,200,20);
        add(inputLabel);

        messageArea = new TextArea();
        messageArea.setBounds(40,110,650,120);
        add(messageArea);

        checkBtn = new Button("Check");
        checkBtn.setBounds(40,250,80,30);
        checkBtn.addActionListener(this);
        add(checkBtn);

        clearBtn = new Button("Clear");
        clearBtn.setBounds(140,250,80,30);
        clearBtn.addActionListener(this);
        add(clearBtn);

        historyBtn = new Button("History");
        historyBtn.setBounds(240,250,80,30);
        historyBtn.addActionListener(this);
        add(historyBtn);

        statsBtn = new Button("Statistics");
        statsBtn.setBounds(340,250,80,30);
        statsBtn.addActionListener(this);
        add(statsBtn);

        exitBtn = new Button("Exit");
        exitBtn.setBounds(440,250,80,30);
        exitBtn.addActionListener(this);
        add(exitBtn);

        resultLabel = new Label("Result : ");
        resultLabel.setBounds(40,300,300,20);
        add(resultLabel);

        scoreLabel = new Label("Spam Score : ");
        scoreLabel.setBounds(40,330,300,20);
        add(scoreLabel);

        typeLabel = new Label("Message Type : ");
        typeLabel.setBounds(40,360,300,20);
        add(typeLabel);

        lengthLabel = new Label("Length : ");
        lengthLabel.setBounds(40,390,300,20);
        add(lengthLabel);

        timeLabel = new Label("Checked At : ");
        timeLabel.setBounds(40,420,600,20);
        add(timeLabel);

        outputArea = new TextArea();
        outputArea.setBounds(40,450,650,130);
        outputArea.setEditable(false);
        add(outputArea);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==checkBtn){

            String msg = messageArea.getText().toLowerCase();

            int score = 0;
            String matched = "";

            for(String word : spamWords){

                if(msg.contains(word)){
                    score++;
                    matched += word + "\n";
                }

            }
            scoreLabel.setText("Spam Score : " + score);
            lengthLabel.setText("Length : " + msg.length() + " Characters");
            timeLabel.setText("Checked At : " + LocalDateTime.now());

            if(msg.contains("@")){
                typeLabel.setText("Message Type : Email");
            } else {
                typeLabel.setText("Message Type : SMS");
            }

            if(score >= 6){
                resultLabel.setText("Result : HIGH SPAM");
                spamCount++;
                history.add("HIGH SPAM : " + msg);
            }
            else if(score >= 3){
                resultLabel.setText("Result : MEDIUM SPAM");
                spamCount++;
                history.add("MEDIUM SPAM : " + msg);
            }
            else{
                resultLabel.setText("Result : SAFE MESSAGE");
                safeCount++;
                history.add("SAFE : " + msg);
            }

            outputArea.setText("");

            if(matched.equals("")){
                outputArea.append("No Spam Keywords Found\n");
            }
            else{
                outputArea.append("Matched Keywords:\n");
                outputArea.append(matched);
            }

        }

        else if(e.getSource()==clearBtn){

            messageArea.setText("");
            outputArea.setText("");
            resultLabel.setText("Result : ");
            scoreLabel.setText("Spam Score : ");
            typeLabel.setText("Message Type : ");
            lengthLabel.setText("Length : ");
            timeLabel.setText("Checked At : ");

        }

        else if(e.getSource()==historyBtn){

            outputArea.setText("===== HISTORY =====\n");

            if(history.isEmpty()){
                outputArea.append("No messages checked yet.");
            }
            else{
                for(int i=0;i<history.size();i++){
                    outputArea.append((i+1)+". "+history.get(i)+"\n");
                }
            }

        }

        else if(e.getSource()==statsBtn){

            outputArea.setText("===== STATISTICS =====\n");
            outputArea.append("Spam Messages : " + spamCount + "\n");
            outputArea.append("Safe Messages : " + safeCount + "\n");
            outputArea.append("Total Messages : " + (spamCount + safeCount));

        }

        else if(e.getSource()==exitBtn){

            dispose();

        }

    }

    public static void main(String[] args){

        new SpamClassifier();

    }

}