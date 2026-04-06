package specialdatatypeenum;

public enum Week {
	
	
		MONDAY(1),TUESDAY(2),WEDNESDAY(3),THURDAY(4),FIRDAY(5),SATURDAY(6),SUNDAY(7);
	
	int index;
	
	private Week(int index) {
		this.index= index;
	}


}
