package ModelLogic;
public abstract class Person
{
  private String firstName, lastName, cprNo;

  public Person(String firstName, String lastName, String cprNo){
    this.firstName=firstName;
    this.lastName=lastName;
    this.cprNo=cprNo;
  }
  public boolean equals(Object obj) { // Bør den måske ligge i subklassen?
    if (!(obj instanceof Person))
      return false;
    Person other = (Person) obj;
    return cprNo.equals(other.cprNo);
  }

  public String getFirstName() {return firstName;}
  public void setFirstName(String firstName) {this.firstName = firstName;}
  public String getLastName() {return lastName;}
  public void setLastName(String lastName) {this.lastName = lastName;}
  public String getFullName(){return firstName +" "+ lastName;}
  public String getCprNo() {return cprNo;}
  public void setCprNo(String cprNo) {this.cprNo = cprNo;}
}
