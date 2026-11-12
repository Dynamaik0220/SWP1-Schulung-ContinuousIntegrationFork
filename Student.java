

public class Student implements Comparable<Student> {
	private final String nachname;
	private final String vornmae;
	private final String studiengang;
	private final int matNr;

	public Student(String nachname, String vornmae, String studiengang, int matNr) {
		this.nachname = nachname;
		this.vornmae = vornmae;
		this.studiengang = studiengang;
		this.matNr = matNr;
	}

    @Override
	public String toString() {
		return "Name: " + nachname + ", " + vornmae + " | Studiengang: " + studiengang + " | MatNr.: " + matNr;
	}
	@Override
	public int compareTo(Student o) {
		return nachname.compareTo(o.nachname);
	}
}