package innerclasses;

import innerclasses.InnerConcept11.inn;

public class InnerConcept11sub {

	public static void main(String[] args) {
		InnerConcept11sub exe = new InnerConcept11sub();
		test qw = exe.new test();
		qw.man();

	}
	
	public class test{
		public void man() {
			InnerConcept11 vg = new InnerConcept11();
			inn bb = vg.new inn();
			bb.add();
		}
	}

}
