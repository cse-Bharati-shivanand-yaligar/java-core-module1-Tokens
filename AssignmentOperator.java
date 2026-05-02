class AssignmentOperator
{
  public static void main(String[] args)
  {
     int i=20;
     System.out.println("i is = "+i);
     i+=50;
     System.out.println("i is = "+i);
     int j=10;
     System.out.println("j is = "+j);
     int k=20;
     System.out.println("k is = "+k);
     int res=(j+=25)*(k-=50);
     System.out.println("Result is = "+res);
  }
}