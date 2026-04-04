class FirstThreeDuplicateEle {
    public static void main(String[] args) {
        int a[] = { 10, 20, 10, 30, 40, 20, 50, 40, 50 };
        boolean b[] = new boolean[a.length];
        int num = 0;
        for(int i=0;i<a.length;i++){
        
            if (b[i] == false) 
            {
                     int count = 1;
                for (int j = i+1; j < a.length; j++) {
                    if (a[i] == a[j]) {
                        count++;
                        b[j] = true;
                    }

                }
                if (count > 1) {
                    System.out.println(a[i]);
                    num++;
                    if(num==3)//we can  alos wirite num >=3
                        break;  
                }
            }
        }
    }
}