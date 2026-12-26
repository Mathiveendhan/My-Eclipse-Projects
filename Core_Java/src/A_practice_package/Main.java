package A_practice_package;

class Main{
	public static int factorial(int n) {
		int p=1;
		while(n!=0) {
			p*=n;
			n--;
		}
		return p;
	}
	public static int check(int n) {
		int sum=0;
		while(n!=0) {
			int r=n%10;
			sum+=factorial(r);
			n=n/10;
		}                      
		return sum;
	}
	public static void main(String[] args) {
		int num=145;
		System.out.println(check(num)==num);
	}
}

//class Main{
//	
//	static int count=5;
//	int count1=2;
//	
//	void disp() {
//		System.out.println(count);
//		System.out.println(count1);
//		System.out.println("non static method");
//	}
//	
//	static void disp1() {
//		System.out.println(count);
////		System.out.println(count1);
//		System.out.println("static method");
//	}                                                                   
//	
//	public static void main(String[] args) {
//		Main m=new Main();
//		
//		disp1();
//		m.disp();
//		
//	}
//}



//class Main {
//	public static void main(String[] args) {
//		int[] arr = { 1, 0, 1, 1, 0, 1, 0, 1 };
//		int l = 0, r = 1;
//		while (r < arr.length) {
//			if (arr[l] == 0) {
//				l++;
//			}
//			if (arr[r] == 0) {
//				int t = arr[r];
//				arr[r] = arr[l];
//				arr[l] = t;
//				l++;
//			}
//			r++;
//		}
//		System.out.println(Arrays.toString(arr));
//	}
//}

//interface a{
//	abstract void disp();
//	static void hi() {
//		System.out.println("hello");
//	}
//}
//class impl implements a{
//	public void disp() {
//		System.out.println("hi");
//	}
//	
//}
//class Main{
//	public static void main(String[] args) {
//		impl i=new impl();
//		i.disp();
//		a.hi();
//	}
//}

//class Main {
//	static int call(int hour, int min) {
//		if (hour < 0)
//			return -1;
//		if (min < 0)
//			return -2;
//		int money = 0;
//		int totalInMin = (hour * 60) + min;
//		if (totalInMin <= 15) {
//			money = 0;
//		} else if (totalInMin <= 120) {
//			money = 5;
//		} else if (totalInMin <= 300) {
//			money = 10;
//		} else {
//			int extraMin = (totalInMin - 300) / 60;
//			money = 10 + extraMin;
//		}
//		return money;
//	}
//
//	public static void main(String[] args) {
//		System.out.println(call(6, 45));
//
//	}
//}
//class Main {
//	public static void main(String[] args) {
//		String[] arr = { "bat","cat","hat","art","egg","fish"};
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr.length-1-i;j++) {
//				if((arr[j].compareTo(arr[j+1]))>0) {
//					String t=arr[j];
//					arr[j]=arr[j+1];
//					arr[j+1]=t;
//				}
//			}
//		}
//		System.out.println(Arrays.toString(arr));
//	}
//}

//class Main{
//	public static void main(String[] args) {
//		String[] str= {"flower","flow","flight"};
//		String compare=str[0];
//		for(int i=1;i<str.length;i++) {
//			while(str[i].indexOf(compare)!=0) {
//				compare=compare.substring(0,compare.length()-1);
//			}
//		}
//		System.out.println(compare);
//	}
//}

//class Main{
//	public static void main(String[] args) {
//		String[] str= {"eat","tea","tan","ate","nat","bat"};
//		Map<String,ArrayList<String>> map=new HashMap<String,ArrayList<String>>();
//		for(String s:str) {
//			char[] ch=s.toCharArray();
//			Arrays.sort(ch);
//			String s1=new String(ch);
//			map.putIfAbsent(s1, new ArrayList<>());
//			map.get(s1).add(s);
//		}
//// map.forEach((a,b)->{ / System.out.println(b); / });
//		
//		List<ArrayList<String>> ans=new ArrayList<ArrayList<String>>(map.values());
//		for(List<String> a:ans) {
//			System.out.println(a);
//		}
//	}
//}