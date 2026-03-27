package ex02;

import java.time.LocalDate;
import java.util.Scanner;


//입력 1줄 -> 결과 1줄
//입력 data : 사번,이름,입사일,월급,부서번호
//출력      : 사번,이름,입사일,월급,보너스,수령액,부서명

//금액은 소수이하 두자리로 반올림
//보너스   =  근무연수에 따라 월급의 0.5% 로 계산한다
//수령액   =  월급 + 보너스
//부서명   =  10:인사,20:자재,30:총무,40:연구개발,50:생산,60:서비스

//모든기능은 class에 구현한다.
//입력data
//사번,이름,입사일,월급,부서번호
/*
100,사나,20110101,300.0,10      
200,모모,20120301,270.0,20      
300,정연,20091003,250.0,30      
400,나연,20110105,220.0,40      
500,미나,20180401,170.0,60      
600,쯔위,20150801,200.0,50      
*/

interface Ipo{
	void input();
	void process();
	void output();
}

class ProdVo {
	//입력 data : 사번,이름,입사일,월급,부서번호
	private int num;
	private String name;
	private int date;
	private double pay;
	private int conum;
	
	//출력      : 보너스,수령액,부서명
	private double bon;
	private double bonpay;
	private String coname;
	private int year; // = LocalDate.now().getYear();
	private int workdate;
	
	// Constructor
	public ProdVo(int num, String name, int date, double pay, int conum) {
		// super();
		this.num = num;
		this.name = name;
		this.date = date;
		this.pay = pay;
		this.conum = conum;
	
	
    }

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDate() {
		return date;
	}

	public void setDate(int date) {
		this.date = date;
	}

	public double getPay() {
		return pay;
	}

	public void setPay(double pay) {
		this.pay = pay;
	}

	public int getConum() {
		return conum;
	}

	public void setConum(int conum) {
		this.conum = conum;
	}

	public double getBon() {
		return bon;
	}

	public void setBon(double bon) {
		this.bon = bon;
	}

	public double getBonpay() {
		return bonpay;
	}

	public void setBonpay(double bonpay) {
		this.bonpay = bonpay;
	}

	public String getConame() {
		return coname;
	}

	public void setConame(String coname) {
		this.coname = coname;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getWorkdate() {
		return workdate;
	}

	public void setWorkdate(int workdate) {
		this.workdate = workdate;
	}

	// toString
	@Override
	public String toString() {
		return "ProdVo [num=" + num + ", name=" + name + ", date=" + date + ", pay=" + pay + ", conum=" + conum
				+ ", bon=" + bon + ", bonpay=" + bonpay + ", coname=" + coname + ", year=" + year + ", workdate="
				+ workdate + "]";
	}

	
	
}

class Product implements Ipo {
	
	private ProdVo p;

	@Override
	public void input() {
		Scanner in = new Scanner(System.in);
		
		System.out.println("입력:사번,이름,입사일,월급,부서번호");
		String line  = in.nextLine();
		String [] li = line.trim().split(",");
		int    num   = Integer.parseInt(li[0].trim());
		String name  = li[1].trim();
		int    date  = Integer.parseInt(li[2].trim());
		double pay   = Double.parseDouble(li[3].trim());
		int    conum = Integer.parseInt(li[4].trim());
		
		p = new ProdVo(num, name, date, pay, conum);
		System.out.println( p );
		
	}

	@Override
	public void process() {
		//부서명   =  10:인사,20:자재,30:총무,40:연구개발,50:생산,60:서비스
		int conum = p.getConum();
		String coname = "";
		switch(conum) {
		case 10: coname = "인사";     break;
		case 20: coname = "자재";     break;
		case 30: coname = "총무";     break;
		case 40: coname = "연구개발"; break;
		case 50: coname = "생산";     break;
		case 60: coname = "서비스";   break;
		}
		p.setConame( coname );
		
		
		p.setYear(LocalDate.now().getYear());
		
		p.setWorkdate(p.getYear() - (int)(p.getDate()/10000));
		
		// 보너스   =  근무연수에 따라 월급의 0.5% 로 계산한다
		p.setBon((p.getPay() * (p.getWorkdate()* 0.5))/100);
		
		//수령액   =  월급 + 보너스
		p.setBonpay(p.getPay() + p.getBon());
		
	}

	@Override
	public void output() {
		//출력     : 사번,이름,입사일,월급,보너스,수령액,부서명
		// num, name, date, pay, bon, bonpay, coname
		String title = "사번  이름    입사일     월급   보너스   수령액  부서명";
		String fmt   = "%d   %s   %d   %.2f   %.2f   %.2f   %s";
		System.out.println(title);
		System.out.printf( fmt, p.getNum(), p.getName(), p.getDate(), p.getPay(), p.getBon(), p.getBonpay(), p.getConame() );
		
		
	}
	
}








public class TestEx {

	public static void main(String[] args) {
		
		Product p = new Product();
		p.input();
		p.process();
		p.output();
		
		
	} // main

} // class TestEx

















