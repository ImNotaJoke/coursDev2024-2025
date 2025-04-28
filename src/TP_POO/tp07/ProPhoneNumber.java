package TP_POO.tp07;

import tdOO.td01.PhoneNumber;

public class ProPhoneNumber {
    private PhoneNumber numbers;
    private UniversityDepartment dept;

    public ProPhoneNumber(String num,UniversityDepartment dept){
        this.dept = dept;
        int tmp1 = Integer.parseInt(num.substring(0,2));
        int tmp2 = Integer.parseInt(num.substring(2));
        this.numbers = new PhoneNumber(33, 3, 20, this.dept.getDiallingCode(), tmp1, tmp2);
    }

    public UniversityDepartment getDepartment() {
        return dept;
    }
    public String internToString(){
        return shortNumber() + "(" + this.dept.getLableShort() + ")";
    }


    public String externToString(){
        return numbers.internationalFormat() +" (" + this.dept.getLabelLong() + ")";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((numbers == null) ? 0 : numbers.hashCode());
        result = prime * result + ((dept == null) ? 0 : dept.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        ProPhoneNumber other = (ProPhoneNumber) obj;
        if (numbers == null) {
            if (other.numbers != null)
                return false;
        } else if (!numbers.equals(other.numbers))
            return false;
        if (dept != other.dept)
            return false;
        return true;
    }

    public String shortNumber(){
        String temp = numbers.standardFormat();
        temp = temp.replace(".", "");
        temp=temp.substring(temp.length()-5);
        return temp;
    }

    boolean equals(String fourDigits){
        return fourDigits.equals(this.shortNumber().substring(1));
    }

}
