package specialdatatypeenum;

public class Days {

	public static void main(String[] args) {
		
		Week days[] = Week.values();
		for (Week week : days) {
			System.out.println(week);
		}
		
		
		Week day = Week.THURDAY;
		
		if(day==Week.MONDAY||
				day==Week.TUESDAY||
				day==Week.WEDNESDAY||
				day==Week.THURDAY||
				day==Week.FIRDAY) {
			System.out.println("its weekend"+"and it day is "+day.index);
		}
		else if (day==Week.SATURDAY||day==Week.SUNDAY) {
			System.out.println("its weekend"+"and it day is "+day.index);
		}
		
		switch(day) {
		case MONDAY,TUESDAY,WEDNESDAY,THURDAY,FIRDAY:
		System.out.println("its weekday"+"and it day is "+day.index);
		break;
		case SATURDAY,SUNDAY:
			System.out.println("its weekend"+"and it day is "+day.index);
		}
		
		switch(day) {
		case MONDAY,TUESDAY,WEDNESDAY,THURDAY,FIRDAY->System.out.println("its weekday"+"and it day is "+day.index);
		case SATURDAY,SUNDAY->System.out.println("its weekend"+"and it day is "+day.index);
		}

	}

}
