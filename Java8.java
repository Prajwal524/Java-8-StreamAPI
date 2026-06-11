package com.dcl.Scenario;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.spi.DateFormatProvider;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.mysql.cj.protocol.a.LocalDateTimeValueEncoder;


class Emp {
	Integer id;
	String fname;
	String lname;
	String job;
	Double salary;
	Integer dno;

	public Emp(Integer id, String fname, String lname, String job, Double salary, Integer dno) {
		super();
		this.id = id;
		this.fname = fname;
		this.lname = lname;
		this.job = job;
		this.salary = salary;
		this.dno = dno;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", fname=" + fname + ", lname=" + lname + ", job=" + job + ", salary=" + salary
				+ ", dno=" + dno + "]";
	}
}

class Dept {
	Integer dno;
	String dname;
	Integer lid;

	public Dept(Integer dno, String dname, Integer lid) {
		super();
		this.dno = dno;
		this.dname = dname;
		this.lid = lid;
	}

	@Override
	public String toString() {
		return "Dept [dno=" + dno + ", dname=" + dname + ", lid=" + lid + "]";
	}
}

class DBConnection {
	public static Connection reqCon() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_1", "root", "root");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return con;
	}

	public static List<Emp> getEmp() {
		List<Emp> elist = new ArrayList();
		Emp e1 = null;
		Connection con = reqCon();
		try {
			PreparedStatement ps = con.prepareStatement("Select * from emp");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				e1 = new Emp(rs.getInt("EID"), rs.getString("FNAME"), rs.getString("LNAME"), rs.getString("JOB"),
						rs.getDouble("SAL"), rs.getInt("DNO"));
				elist.add(e1);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return elist;
	}

	public static List<Dept> getDept() {

		List<Dept> dlist = new ArrayList();
		Connection con = reqCon();
		Dept d = null;

		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/company_1", "root", "root");
			PreparedStatement sp = con.prepareStatement("Select * from dept");
			ResultSet rs = sp.executeQuery();
			while (rs.next()) {
				d = new Dept(rs.getInt(1), rs.getString(2), rs.getInt(3));
				dlist.add(d);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dlist;
	}
}

public class Java8 {
	public static void main(String[] args) {

//		System.out.println(args.length);
//		System.out.println(args[0]);

		List<Emp> elist = DBConnection.getEmp();
		List<Dept> dlist = DBConnection.getDept();

		// 1.wap to display the data employees who is working as salesman;
		System.out.println("--1. All Salesman--");
		elist.stream()  // create the stream
		     .filter(n -> n.job.equalsIgnoreCase("salesman"))  // filter salesman record
		     .forEach(System.out::println);  // Iterate through the list collection

		
		System.out.println("\n--2. 112 Dno details--");
		elist.stream()
		     .filter(e -> e.dno == 112 )
		     .forEach(System.out::println);
		
		
		System.out.println("\n--3. Not ceo's--");
		elist.stream()
		     .filter(e -> !e.job.equalsIgnoreCase("ceo"))
		     .forEach(System.out::println);
		
		
		System.out.println("\n--4. Sal > 45000--");
		elist.stream()
		     .filter(e -> e.salary > 45000)
		     .forEach(System.out::println);
		
		
		System.out.println("\n--5. Name starts with s--");
		elist.stream()
		     .filter(e -> e.fname.toLowerCase().startsWith("s"))
		     .forEach(System.out::println);
		
		
		System.out.println("\n--.6 Job role name starts with d--");
		elist.stream()
		     .filter(e -> e.job.toLowerCase().startsWith("d"))
		     .forEach(System.out::println);
		
		
		System.out.println("\n--.7 emp working is Salesman or Manager--");
		elist.stream()
		     .filter(e -> e.job.equalsIgnoreCase("salesman") 
		    		 || e.job.equalsIgnoreCase("manager"))
		     .forEach(System.out::println);
		
		
		System.out.println("\n--.8 emp  40000 < sal < 100000 --");
		elist.stream()
		     .filter(e -> e.salary > 40000 && e.salary < 100000)
		     .forEach(System.out::println);
		
		
		System.out.println("\n--9. name ends with I or Y--");
		elist.stream()
		     .filter(e -> e.lname.toLowerCase().endsWith("i") 
		    		 || e.lname.toLowerCase().endsWith("y"))
		     .forEach(System.out::println);
		
		
		System.out.println("\n--.10 emp working is Salesman or Manager in dept 110 or 111--");
		elist.stream()
		     .filter(e -> (e.job.equalsIgnoreCase("salesman") 
		    		 || e.job.equalsIgnoreCase("manager"))
	                 && (e.dno == 110 || e.dno == 111))
		     .forEach(System.out::println);
		
		
		System.out.println("\n--11. emp's sal > 35000");
		Stream<Emp> s1 = elist.stream();
		Consumer<Emp> c = System.out::println;
		Predicate<Emp> p = (e) -> e.salary > 35000 ;
		Stream<Emp> s2 = s1.filter(p);
		s2.forEach(c);
		
		
		System.out.println("\n-- Annual Salary --");
		Function<Emp, Double> f = e -> e.salary * 12;
		elist.stream()
		     .forEach(e -> System.out.println(f.apply(e)));
		
		
		System.out.println("\n-- Employee Full Name --");
		Function<Emp, String> f1 =
				e -> e.fname + " " + e.lname;
				elist.stream()
				.forEach(e -> System.out.println(f1.apply(e)));
				
				
		System.out.println("\nEmp names starts with 's' ");		
		elist.stream()
		     .filter( e -> e.fname.toLowerCase().startsWith("s"))
		     .forEach( e -> System.out.println(e.fname));
		
		
		System.out.println("\n12. All first names in uppercase");
		elist.stream()
		     .filter(e -> e.fname.toLowerCase().startsWith("s"))
		     .map(e->e.fname.toUpperCase())
		     .forEach(System.out::println);
		
		
		System.out.println("\n13. Name and sal for sal > 50000");
		elist.stream()
		     .filter( e-> e.salary > 50000)
		     .map( e-> e.fname +" "+e.lname+ " " + e.salary)
		     .forEach(System.out::println);
		
		
		System.out.println("\n14. name , job , dno , if emp is developer or tester in dept no 113");
		elist.stream()
		     .filter( e-> e.job.equalsIgnoreCase("developer") || 
		    		 e.job.equalsIgnoreCase("tester") && e.dno == 113)
		     .map(e->e.fname + " - " + e.job + " - " + e.dno)
		     .forEach(System.out::println);
		
		
		System.out.println("\n15. Emp full name using map");
		elist.stream()
		     .map(e->e.fname + " " + e.lname)
		     .forEach(System.out::println);
		
		
		System.out.println("\n16. Emp name in Siddarth Patil => Siddarth.P");
		elist.stream()
		     .map( e-> e.fname + "." + e.lname.substring(0,1))  //Prajwal Acharya
		     .forEach(System.out::println);
		
		
		System.out.println("\n17. Half full name");
		elist.stream()
		     .map( e-> e.fname.substring(0, e.fname.length()/2))
		     .forEach(System.out::println);
		
		
		System.out.println("\n18. fname and lname if exceeds 4 character");
		elist.stream()
		     .filter( e1-> e1.fname.length() > 4)
		     .map( e-> e.fname +" " + e.lname)
		     .forEach(System.out::println);
		
		
		System.out.println("\n19. job role from empData");
		elist.stream()
		     .map(e -> e.job)
		     .distinct()  
		     .forEach(System.out::println);
		
		
		System.out.println("\n20. Diff depts in emp Data");
		elist.stream()
		     .map(e-> e.dno)
		     .distinct()
		     .forEach(System.out::println);
		
		
		System.out.println("\n21. emp fname , lname , sal , if the emp is Salesman or Manager");
		elist.stream()
		     .filter( e -> e.job.equalsIgnoreCase("salesman") 
		    		 || e.job.equalsIgnoreCase("manager"))
		     .map(e -> e.fname +" "+ e.lname + " " + e.salary+" " +e.job)
		     .forEach(System.out::println);
		
		
		System.out.println("\n22. first 5 emp data from emp list");
		elist.stream()
		     .limit(5)
		     .forEach(System.out::println);
		
		
		System.out.println("\n23. first 4 emp fname ");
		elist.stream()
		     .map(e-> e.fname)
		     .limit(4)
		     .forEach(System.out::println);
		
		
		System.out.println("\n24. 4th emp data");
		elist.stream()
		     .skip(3)
		     .limit(1)
		     .forEach(System.out::println);
		
		
		System.out.println("\n25. display first 10 record");
		elist.stream()
		     .limit(10)
		     .forEach(System.out::println);
		
		     
		System.out.println("\n26. display 7th emp data");
		elist.stream()
		     .skip(6)
		     .limit(1)
		     .forEach(System.out::println);
		
		
		System.out.println("\n27. display 8th , 9th emp data");
		elist.stream()
		     .skip(7)
		     .limit(2)
		     .forEach(System.out::println);
		
		
		System.out.println("\n28. display first 3 emp data having even emp id ");
		elist.stream()
		     .filter(e-> e.id % 2 == 0)
		     .limit(3)
		     .forEach(System.out::println);
		
		
		System.out.println("\n29. emp records in asc order of sal");
		elist.stream()
		     .sorted(Comparator.comparing(e-> e.salary))
		     .forEach(System.out::println);
		
		
		System.out.println("\n30. emp records in desc order of alphabetical order");
		elist.stream()
		.sorted(Comparator.comparing((Emp e)->e.fname).reversed())
		.map(e1->e1.fname)
		.forEach(System.out::println);
		
		
		System.out.println("\n31. emp records in desc order of sal");
		elist.stream()
		     .sorted(Comparator.comparing((Emp e)->e.salary).reversed())
		     .map(e1->e1.salary)
		     .distinct()
		     .forEach(System.out::println);
		
		
		System.out.println("\n32. last 4 record of emp data");
		elist.stream()
		     .sorted(Comparator.comparing((Emp e)->e.id).reversed())
		     .limit(4)
		     .forEach(System.out::println);
		
		
		System.out.println("\n33. 2nd max sal");
		elist.stream()
		     .sorted(Comparator.comparing((Emp e)-> e.salary).reversed())
		     .skip(1)
		     .distinct()
		     .limit(1)
		     .forEach(System.out::println);
		
		
		System.out.println("\n34. 3rd min sal");
		elist.stream()
		     .sorted(Comparator.comparing((Emp e)-> e.salary))
		     .map(e->e.salary)
		     .distinct()
		     .skip(2)
		     .limit(1)
		     .forEach(System.out::println);
		
		
		System.out.println("\n35. number of salesman in the list");
		Long salesman_count = 
				elist.stream()
				     .filter(e->e.job.equalsIgnoreCase("salesman"))
				     .count();
		System.out.println(salesman_count);
		
		
		System.out.println("\n36. name starts with S or K");
		Long s_k_name = 
			elist.stream()
		     .filter(e->e.fname.toLowerCase().startsWith("s") || e.fname.toLowerCase().startsWith("k"))
		     .count();
		System.out.println(s_k_name);
		
		
		System.out.println("\n37. number of diff job roles ");
		Long diffDept = 
				elist.stream()
				.map(e->e.job)
				.distinct()
				.count();
		System.out.println(diffDept);
				 
		
		System.out.println("\n38. number of dept available");
		Long NoOfcount = 
				elist.stream()
				     .map(e->e.dno)
				     .distinct()
				     .count();
		System.out.println(NoOfcount);
		

		System.out.println("\n39. all salesman , Result must be in list");
		List<Emp> emp_List1 = 
		elist.stream()
				.filter(e->e.job.equalsIgnoreCase("salesman"))
				.collect(Collectors.toList());
       emp_List1.forEach(System.out::println);
		        
       
		System.out.println("\n40. emp fname , lname , sal , deptno ,"
				+ "if the is working as developer or dispatcher , display data in set");
		Set<String> emp_Set1 = 
		elist.stream()
		     .filter(e->e.job.equalsIgnoreCase("developer") || e.job.equalsIgnoreCase("dispatcher"))
             .map(e->e.fname+" "+e.lname+" "+ e.salary+" "+e.dno)		     
             .collect(Collectors.toSet());
	    emp_Set1.forEach(System.out::println);
	    
	    
	    System.out.println("\n41. dept no 113 , o/p  in map");
	    Map<Integer, Emp> map1= 
	    		elist.stream()
	    		     .filter(e->e.dno==113)
	    		     .collect(Collectors.toMap(e->e.id, e->e));
       
	    System.out.println(map1);
	    
	    
	    System.out.println("\n42. all the dept data ");
	    Map<Integer, Emp> map2= 
	    		elist.stream()
	    		.collect(Collectors.toMap(e->e.id, e->e));
	    
	    System.out.println(map2);
	    
	    String name = "Ramu";
	    String name1 = null;
	    Optional<String> opt = Optional.ofNullable(name);
	    Optional<String> opt1 = Optional.ofNullable(name1);
	    System.out.println("\n"+opt.get());
	    System.out.println("\n"+opt.isPresent());
	    System.out.println("\n"+opt.isEmpty());
//	    System.out.println("\n"+opt1.get());
	    System.out.println("\n"+opt1.isPresent());
	    System.out.println("\n"+opt1.isEmpty());
	    System.out.println("\n"+opt1.orElse("No names available"));  // to handle the null pointer exception , print alternate message 
	    
	    
	    System.out.println("\n43. emp data having Max sal from emp elist");
	    Optional<Emp> max_sal = 
	    elist.stream()
	         .collect(Collectors.
	        		 maxBy(Comparator.
	        				 comparing(e->e.salary))
	        		 );
	    System.out.println(max_sal.get());
	    System.out.println(max_sal.orElse(null));
	    
	    
	    System.out.println("\n44. emp data having Min sal from emp elist");
	    
	    Optional<Emp>  min_sal =
	    elist.stream()
	    		     .collect(Collectors.
	    		    		 minBy(Comparator.
	    		    				 comparing(e->e.salary)));
		System.out.println(min_sal.get());		
		System.out.println(min_sal.orElse(null));
		
		
		System.out.println("\n45. max sal in each dept");
		Map<Integer, Optional<Emp>> max_emp_list = 
		elist.stream()
		     .collect(Collectors.groupingBy(e->e.dno ,
		    		            Collectors.maxBy(
		    		            		Comparator.comparing(e->e.salary))));
		max_emp_list.forEach((dno, o)->System.out.println(dno+" "+o.orElse(null)));
		
		
		System.out.println("\n46. min sal in each dept");
		Map<Integer, Optional<Emp>> min_emp_list = 
				elist.stream()
				.collect(Collectors.groupingBy(e->e.dno ,
						Collectors.minBy(
								Comparator.comparing(e->e.salary))));
		min_emp_list.forEach((dno, o)->System.out.println(dno+" "+o.orElse(null)));
		
		
		System.out.println("\n47. the number of emps in each dept");
		Map<Integer, Long> count_dept =
		        elist.stream()
		             .collect(Collectors.groupingBy(e -> e.dno,
		                     Collectors.counting()));

		count_dept.forEach((dno, count) -> System.out.println(dno + " " + count));
		
		
		System.out.println("\n48. no of emp in each job role");
		Map<String,Long> emp_job_count = 
		elist.stream()
		     .collect(Collectors.groupingBy(e->e.job
		    		 ,Collectors.counting()));
		
		emp_job_count.forEach((ejob,count)->System.out.println(ejob+" "+count));
		
		
		System.out.println("\n49. max sal in each job role");
		
		Map<String, Optional<Emp>> sal_count = 
				elist.stream()
				     .collect(Collectors.groupingBy(e->e.job
				    		 ,Collectors.maxBy(Comparator.comparing(e->e.salary))));
		
		sal_count.forEach((ejob,o)->System.out.println(ejob+" "+o.orElse(null)));
		
		
		System.out.println("\n50. avg sal in each job role");
		
		Map<String, Double> avg_sal = 
				elist.stream()
				     .collect(Collectors.groupingBy(e->e.job
				    		 ,Collectors.averagingDouble(e->e.salary)));
		avg_sal.forEach((ejob,avgSal)->System.out.println(ejob+" "+avgSal));
		
		
		System.out.println("\n51. total sal in each job role");
		
		Map<String, Double> sum_sal = 
				elist.stream()
				     .collect(Collectors.groupingBy(e->e.job
				    		 ,Collectors.summingDouble(e->e.salary)));
		sum_sal.forEach((ejob,sumSal)->System.out.println(ejob+" "+sumSal));
		
				
		System.out.println("\n52. first emp from each job list");
		Optional<Emp> first_emp = 
				elist.stream()
				.findFirst();
		System.out.println(first_emp.orElse(null)); 
		
		System.out.println("\n53. first emp from each job role");
		List<Integer> depts = 
				elist.stream()
				.map(e->e.dno)
				.distinct()
				.collect(Collectors.toList());
		
		for(Integer dep : depts) {
			Optional<Emp> o =  elist.stream().filter(e->e.dno==dep).findFirst();
			System.out.println(dep+" - "+ o.orElse(null));
		}
		
		
        System.out.println("\n54. check any emp belong to dept 114 or not");
        Boolean res1 =
        		elist.stream()
        		     .anyMatch(e->e.dno == 114);
        System.out.println(res1);
        
        
        System.out.println("\n54. check any emp belong to dept 115 or not");
        Boolean res2 =
        		elist.stream()
        		.anyMatch(e->e.dno == 115);
        System.out.println(res2);
        
        System.out.println("\nDATE & TIME API\n");
        
        LocalDate ld = LocalDate.now();
        System.out.println("Date is "+ld);
        System.out.println("Year of date is "+ld.getYear());
        System.out.println("Month number of date is "+ld.getMonthValue());
        System.out.println("Month name of date is "+ld.getMonth());
        System.out.println("Day of date is "+ld.getDayOfMonth());
        
        LocalTime lt = LocalTime.now();
        System.out.println("\nOverall Time is "+lt);
        System.out.println("Hour of time "+lt.getHour());
        System.out.println("Minute of time "+lt.getMinute());
        System.out.println("Seconds of time "+lt.getSecond());
        
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println("\nEntire Date with Time "+ldt);
        
        System.out.println("\nTo accept date from user format and convert it into req fromat");
        String date = "20-10-2026";
        DateTimeFormatter formated = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate convertedDate = LocalDate.parse(date, formated);
        System.out.println(convertedDate);
        
        System.out.println("\nObtain the difference b/w two days");
        Period p1 = Period.between(ld, convertedDate);
        Integer days = p1.getDays();
        System.out.println(days);
        
        
        
        
//		System.out.println("--.10 emp working is Salesman or Manager in dept 110 or 111--");
//		elist.stream()
//		     .filter(e -> e.salary > 35000)
//		     .forEach(System.out::println);
		    
	}

}
