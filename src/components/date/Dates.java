package components.date;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import javax.swing.JButton;

public final class Dates extends javax.swing.JPanel {

    private Event event;
    private final int MONTH;
    private final int YEAR;
    private final int DAY;
    private int m;
    private int y;
    private int selectDay = 0;
    private int startDate;
    private int max_of_month;

    public Dates() {
        initComponents();
        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        Date date = new Date();
        String toDay = df.format(date);
        DAY = Integer.valueOf(toDay.split("-")[0]);
        MONTH = Integer.valueOf(toDay.split("-")[1]);
        YEAR = Integer.valueOf(toDay.split("-")[2]);
    }

    public void showDate(int month, int year, SelectedDate select) {
        m = month;
        y = year;
        // selectDay = 0;
        Calendar cd = Calendar.getInstance();
        cd.set(year, month - 1, 1);
        int start = cd.get(Calendar.DAY_OF_WEEK);
        max_of_month = cd.getActualMaximum(Calendar.DAY_OF_MONTH);
        if (start == 1) {
            start += 7;
        }
        clear();
        start += 5;
        startDate = start;
        for (int i = 1; i <= max_of_month; i++) {
            Button cmd = (Button) getComponent(start);
            cmd.setColorSelected(getForeground());
            cmd.setText(i + "");
            if (i == DAY && month == MONTH && year == YEAR) {
                cmd.setBackground(new Color(224, 214, 229));
            } else {
                cmd.setBackground(Color.WHITE);
            }
            if (i == select.getDay() && month == select.getMonth() && year == select.getYear()) {
                cmd.setBackground(getForeground());
                cmd.setForeground(new Color(255, 255, 255));
            }
            start++;
        }
    }

    private void clear() {
        for (int i = 7; i < getComponentCount(); i++) {
            ((JButton) getComponent(i)).setText("");
        }
    }

    public void clearSelected() {
        for (int i = 7; i < getComponentCount(); i++) {
            JButton cmd = (JButton) getComponent(i);
            if (MONTH == m && y == YEAR && !cmd.getText().equals("") && Integer.valueOf(cmd.getText()) == DAY) {
                cmd.setBackground(new Color(224, 214, 229));
                cmd.setForeground(new java.awt.Color(75, 75, 75));
            } else {
                cmd.setBackground(Color.WHITE);
                cmd.setForeground(new java.awt.Color(75, 75, 75));
            }
        }
        selectDay = 0;
    }

    private void addEvent() {
        for (int i = 7; i < getComponentCount(); i++) {
            ((Button) getComponent(i)).setEvent(event);
        }
    }

    public void setSelected(int index) {
        selectDay = index;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmd43 = new javax.swing.JButton();
        cmd42 = new javax.swing.JButton();
        cmd35 = new javax.swing.JButton();
        cmd44 = new javax.swing.JButton();
        cmd36 = new javax.swing.JButton();
        cmd2 = new javax.swing.JButton();
        cmd37 = new javax.swing.JButton();
        cmd3 = new javax.swing.JButton();
        cmd4 = new javax.swing.JButton();
        cmd5 = new javax.swing.JButton();
        cmd6 = new javax.swing.JButton();
        cmd7 = new javax.swing.JButton();
        cmd8 = new javax.swing.JButton();
        cmd9 = new javax.swing.JButton();
        cmd10 = new javax.swing.JButton();
        cmd11 = new javax.swing.JButton();
        cmd12 = new javax.swing.JButton();
        cmd13 = new javax.swing.JButton();
        cmd14 = new javax.swing.JButton();
        cmd15 = new javax.swing.JButton();
        cmd16 = new javax.swing.JButton();
        cmd17 = new javax.swing.JButton();
        cmd18 = new javax.swing.JButton();
        cmd19 = new javax.swing.JButton();
        cmd20 = new javax.swing.JButton();
        cmd21 = new javax.swing.JButton();
        cmd22 = new javax.swing.JButton();
        cmd23 = new javax.swing.JButton();
        cmd24 = new javax.swing.JButton();
        cmd25 = new javax.swing.JButton();
        cmd26 = new javax.swing.JButton();
        cmd27 = new javax.swing.JButton();
        cmd28 = new javax.swing.JButton();
        cmd29 = new javax.swing.JButton();
        cmd30 = new javax.swing.JButton();
        cmd31 = new javax.swing.JButton();
        cmd32 = new javax.swing.JButton();
        cmd33 = new javax.swing.JButton();
        cmd34 = new javax.swing.JButton();
        cmd38 = new javax.swing.JButton();
        cmd39 = new javax.swing.JButton();
        cmd40 = new javax.swing.JButton();
        cmd41 = new javax.swing.JButton();
        cmd45 = new javax.swing.JButton();
        cmd46 = new javax.swing.JButton();
        cmd47 = new javax.swing.JButton();
        cmd48 = new javax.swing.JButton();
        cmd49 = new javax.swing.JButton();
        cmd50 = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new java.awt.GridLayout(7, 7));

        cmd43.setBackground(new java.awt.Color(255, 255, 255));
        cmd43.setForeground(new java.awt.Color(102, 102, 102));
        cmd43.setText("Lun");
        cmd43.setBorder(null);
        add(cmd43);

        cmd42.setBackground(new java.awt.Color(255, 255, 255));
        cmd42.setForeground(new java.awt.Color(102, 102, 102));
        cmd42.setText("Mar");
        cmd42.setBorder(null);
        add(cmd42);

        cmd35.setBackground(new java.awt.Color(255, 255, 255));
        cmd35.setForeground(new java.awt.Color(102, 102, 102));
        cmd35.setText("Mer");
        cmd35.setBorder(null);
        add(cmd35);

        cmd44.setBackground(new java.awt.Color(255, 255, 255));
        cmd44.setForeground(new java.awt.Color(102, 102, 102));
        cmd44.setText("Jeu");
        cmd44.setBorder(null);
        add(cmd44);

        cmd36.setBackground(new java.awt.Color(255, 255, 255));
        cmd36.setForeground(new java.awt.Color(102, 102, 102));
        cmd36.setText("Ven");
        cmd36.setBorder(null);
        add(cmd36);

        cmd2.setBackground(new java.awt.Color(255, 255, 255));
        cmd2.setForeground(new java.awt.Color(102, 102, 102));
        cmd2.setText("Sam");
        cmd2.setBorder(null);
        add(cmd2);

        cmd37.setBackground(new java.awt.Color(255, 255, 255));
        cmd37.setForeground(new java.awt.Color(204, 0, 51));
        cmd37.setText("Dim");
        cmd37.setBorder(null);
        add(cmd37);

        cmd3.setBackground(new java.awt.Color(255, 255, 255));
        cmd3.setForeground(new java.awt.Color(51, 51, 51));
        cmd3.setText("1");
        cmd3.setBorder(null);
        add(cmd3);

        cmd4.setBackground(new java.awt.Color(255, 255, 255));
        cmd4.setForeground(new java.awt.Color(51, 51, 51));
        cmd4.setText("2");
        cmd4.setBorder(null);
        add(cmd4);

        cmd5.setBackground(new java.awt.Color(255, 255, 255));
        cmd5.setForeground(new java.awt.Color(51, 51, 51));
        cmd5.setText("3");
        cmd5.setBorder(null);
        add(cmd5);

        cmd6.setBackground(new java.awt.Color(255, 255, 255));
        cmd6.setForeground(new java.awt.Color(51, 51, 51));
        cmd6.setText("4");
        cmd6.setBorder(null);
        add(cmd6);

        cmd7.setBackground(new java.awt.Color(255, 255, 255));
        cmd7.setForeground(new java.awt.Color(51, 51, 51));
        cmd7.setText("5");
        cmd7.setBorder(null);
        add(cmd7);

        cmd8.setBackground(new java.awt.Color(255, 255, 255));
        cmd8.setForeground(new java.awt.Color(51, 51, 51));
        cmd8.setText("6");
        cmd8.setBorder(null);
        add(cmd8);

        cmd9.setBackground(new java.awt.Color(255, 255, 255));
        cmd9.setForeground(new java.awt.Color(51, 51, 51));
        cmd9.setText("7");
        cmd9.setBorder(null);
        add(cmd9);

        cmd10.setBackground(new java.awt.Color(255, 255, 255));
        cmd10.setForeground(new java.awt.Color(51, 51, 51));
        cmd10.setText("8");
        cmd10.setBorder(null);
        add(cmd10);

        cmd11.setBackground(new java.awt.Color(255, 255, 255));
        cmd11.setForeground(new java.awt.Color(51, 51, 51));
        cmd11.setText("9");
        cmd11.setBorder(null);
        add(cmd11);

        cmd12.setBackground(new java.awt.Color(255, 255, 255));
        cmd12.setForeground(new java.awt.Color(51, 51, 51));
        cmd12.setText("10");
        cmd12.setBorder(null);
        add(cmd12);

        cmd13.setBackground(new java.awt.Color(255, 255, 255));
        cmd13.setForeground(new java.awt.Color(51, 51, 51));
        cmd13.setText("11");
        cmd13.setBorder(null);
        add(cmd13);

        cmd14.setBackground(new java.awt.Color(255, 255, 255));
        cmd14.setForeground(new java.awt.Color(51, 51, 51));
        cmd14.setText("12");
        cmd14.setBorder(null);
        add(cmd14);

        cmd15.setBackground(new java.awt.Color(255, 255, 255));
        cmd15.setForeground(new java.awt.Color(51, 51, 51));
        cmd15.setText("13");
        cmd15.setBorder(null);
        add(cmd15);

        cmd16.setBackground(new java.awt.Color(255, 255, 255));
        cmd16.setForeground(new java.awt.Color(51, 51, 51));
        cmd16.setText("14");
        cmd16.setBorder(null);
        add(cmd16);

        cmd17.setBackground(new java.awt.Color(255, 255, 255));
        cmd17.setForeground(new java.awt.Color(51, 51, 51));
        cmd17.setText("15");
        cmd17.setBorder(null);
        add(cmd17);

        cmd18.setBackground(new java.awt.Color(255, 255, 255));
        cmd18.setForeground(new java.awt.Color(51, 51, 51));
        cmd18.setText("16");
        cmd18.setBorder(null);
        add(cmd18);

        cmd19.setBackground(new java.awt.Color(255, 255, 255));
        cmd19.setForeground(new java.awt.Color(51, 51, 51));
        cmd19.setText("17");
        cmd19.setBorder(null);
        add(cmd19);

        cmd20.setBackground(new java.awt.Color(255, 255, 255));
        cmd20.setForeground(new java.awt.Color(51, 51, 51));
        cmd20.setText("18");
        cmd20.setBorder(null);
        add(cmd20);

        cmd21.setBackground(new java.awt.Color(255, 255, 255));
        cmd21.setForeground(new java.awt.Color(51, 51, 51));
        cmd21.setText("19");
        cmd21.setBorder(null);
        add(cmd21);

        cmd22.setBackground(new java.awt.Color(255, 255, 255));
        cmd22.setForeground(new java.awt.Color(51, 51, 51));
        cmd22.setText("20");
        cmd22.setBorder(null);
        add(cmd22);

        cmd23.setBackground(new java.awt.Color(255, 255, 255));
        cmd23.setForeground(new java.awt.Color(51, 51, 51));
        cmd23.setText("21");
        cmd23.setBorder(null);
        add(cmd23);

        cmd24.setBackground(new java.awt.Color(255, 255, 255));
        cmd24.setForeground(new java.awt.Color(51, 51, 51));
        cmd24.setText("22");
        cmd24.setBorder(null);
        add(cmd24);

        cmd25.setBackground(new java.awt.Color(255, 255, 255));
        cmd25.setForeground(new java.awt.Color(51, 51, 51));
        cmd25.setText("23");
        cmd25.setBorder(null);
        add(cmd25);

        cmd26.setBackground(new java.awt.Color(255, 255, 255));
        cmd26.setForeground(new java.awt.Color(51, 51, 51));
        cmd26.setText("24");
        cmd26.setBorder(null);
        add(cmd26);

        cmd27.setBackground(new java.awt.Color(255, 255, 255));
        cmd27.setForeground(new java.awt.Color(51, 51, 51));
        cmd27.setText("25");
        cmd27.setBorder(null);
        add(cmd27);

        cmd28.setBackground(new java.awt.Color(255, 255, 255));
        cmd28.setForeground(new java.awt.Color(51, 51, 51));
        cmd28.setText("26");
        cmd28.setBorder(null);
        add(cmd28);

        cmd29.setBackground(new java.awt.Color(255, 255, 255));
        cmd29.setForeground(new java.awt.Color(51, 51, 51));
        cmd29.setText("27");
        cmd29.setBorder(null);
        add(cmd29);

        cmd30.setBackground(new java.awt.Color(255, 255, 255));
        cmd30.setForeground(new java.awt.Color(51, 51, 51));
        cmd30.setText("28");
        cmd30.setBorder(null);
        add(cmd30);

        cmd31.setBackground(new java.awt.Color(255, 255, 255));
        cmd31.setForeground(new java.awt.Color(51, 51, 51));
        cmd31.setText("29");
        cmd31.setBorder(null);
        add(cmd31);

        cmd32.setBackground(new java.awt.Color(255, 255, 255));
        cmd32.setForeground(new java.awt.Color(51, 51, 51));
        cmd32.setText("30");
        cmd32.setBorder(null);
        add(cmd32);

        cmd33.setBackground(new java.awt.Color(255, 255, 255));
        cmd33.setForeground(new java.awt.Color(51, 51, 51));
        cmd33.setText("31");
        cmd33.setBorder(null);
        add(cmd33);

        cmd34.setBackground(new java.awt.Color(255, 255, 255));
        cmd34.setForeground(new java.awt.Color(51, 51, 51));
        cmd34.setBorder(null);
        add(cmd34);

        cmd38.setBackground(new java.awt.Color(255, 255, 255));
        cmd38.setForeground(new java.awt.Color(51, 51, 51));
        cmd38.setBorder(null);
        add(cmd38);

        cmd39.setBackground(new java.awt.Color(255, 255, 255));
        cmd39.setForeground(new java.awt.Color(51, 51, 51));
        cmd39.setBorder(null);
        add(cmd39);

        cmd40.setBackground(new java.awt.Color(255, 255, 255));
        cmd40.setForeground(new java.awt.Color(51, 51, 51));
        cmd40.setBorder(null);
        add(cmd40);

        cmd41.setBackground(new java.awt.Color(255, 255, 255));
        cmd41.setForeground(new java.awt.Color(51, 51, 51));
        cmd41.setBorder(null);
        add(cmd41);

        cmd45.setBackground(new java.awt.Color(255, 255, 255));
        cmd45.setForeground(new java.awt.Color(51, 51, 51));
        cmd45.setBorder(null);
        add(cmd45);

        cmd46.setBackground(new java.awt.Color(255, 255, 255));
        cmd46.setForeground(new java.awt.Color(51, 51, 51));
        cmd46.setBorder(null);
        add(cmd46);

        cmd47.setBackground(new java.awt.Color(255, 255, 255));
        cmd47.setForeground(new java.awt.Color(51, 51, 51));
        cmd47.setBorder(null);
        add(cmd47);

        cmd48.setBackground(new java.awt.Color(255, 255, 255));
        cmd48.setForeground(new java.awt.Color(51, 51, 51));
        cmd48.setBorder(null);
        add(cmd48);

        cmd49.setBackground(new java.awt.Color(255, 255, 255));
        cmd49.setForeground(new java.awt.Color(51, 51, 51));
        cmd49.setBorder(null);
        add(cmd49);

        cmd50.setBackground(new java.awt.Color(255, 255, 255));
        cmd50.setForeground(new java.awt.Color(51, 51, 51));
        cmd50.setBorder(null);
        add(cmd50);
    }// </editor-fold>//GEN-END:initComponents

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
        addEvent();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cmd10;
    private javax.swing.JButton cmd11;
    private javax.swing.JButton cmd12;
    private javax.swing.JButton cmd13;
    private javax.swing.JButton cmd14;
    private javax.swing.JButton cmd15;
    private javax.swing.JButton cmd16;
    private javax.swing.JButton cmd17;
    private javax.swing.JButton cmd18;
    private javax.swing.JButton cmd19;
    private javax.swing.JButton cmd2;
    private javax.swing.JButton cmd20;
    private javax.swing.JButton cmd21;
    private javax.swing.JButton cmd22;
    private javax.swing.JButton cmd23;
    private javax.swing.JButton cmd24;
    private javax.swing.JButton cmd25;
    private javax.swing.JButton cmd26;
    private javax.swing.JButton cmd27;
    private javax.swing.JButton cmd28;
    private javax.swing.JButton cmd29;
    private javax.swing.JButton cmd3;
    private javax.swing.JButton cmd30;
    private javax.swing.JButton cmd31;
    private javax.swing.JButton cmd32;
    private javax.swing.JButton cmd33;
    private javax.swing.JButton cmd34;
    private javax.swing.JButton cmd35;
    private javax.swing.JButton cmd36;
    private javax.swing.JButton cmd37;
    private javax.swing.JButton cmd38;
    private javax.swing.JButton cmd39;
    private javax.swing.JButton cmd4;
    private javax.swing.JButton cmd40;
    private javax.swing.JButton cmd41;
    private javax.swing.JButton cmd42;
    private javax.swing.JButton cmd43;
    private javax.swing.JButton cmd44;
    private javax.swing.JButton cmd45;
    private javax.swing.JButton cmd46;
    private javax.swing.JButton cmd47;
    private javax.swing.JButton cmd48;
    private javax.swing.JButton cmd49;
    private javax.swing.JButton cmd5;
    private javax.swing.JButton cmd50;
    private javax.swing.JButton cmd6;
    private javax.swing.JButton cmd7;
    private javax.swing.JButton cmd8;
    private javax.swing.JButton cmd9;
    // End of variables declaration//GEN-END:variables

    public void next() {
        if (selectDay == max_of_month) {
            selectDay = 0;
        }
        JButton cmd = (JButton) getComponent(startDate - 1 + selectDay + 1);
        String n = cmd.getText();
        if (!n.equals("") && Integer.valueOf(n) <= max_of_month) {
            selectDay++;
            event.execute(null, selectDay);
            cmd.setBackground(new Color(206, 110, 245));
        }
    }

    public void back() {
        if (selectDay <= 1) {
            selectDay = max_of_month + 1;
        }
        JButton cmd = (JButton) getComponent(startDate - 1 + selectDay - 1);
        String n = cmd.getText();
        if (!n.equals("") && cmd.getName() != null) {
            selectDay--;
            event.execute(null, selectDay);
            cmd.setBackground(new Color(206, 110, 245));
        }
    }

    public void up() {
        JButton cmd = (JButton) getComponent(startDate - 1 + selectDay - 7);
        String n = cmd.getText();
        if (!n.equals("") && cmd.getName() != null) {
            selectDay -= 7;
            event.execute(null, selectDay);
            cmd.setBackground(new Color(206, 110, 245));
        }
    }

    public void down() {
        if (getComponents().length > startDate - 1 + selectDay + 7) {
            JButton cmd = (JButton) getComponent(startDate - 1 + selectDay + 7);
            String n = cmd.getText();
            if (!n.equals("") && cmd.getName() != null) {
                selectDay += 7;
                event.execute(null, selectDay);
                cmd.setBackground(new Color(206, 110, 245));
            }
        }
    }

}
