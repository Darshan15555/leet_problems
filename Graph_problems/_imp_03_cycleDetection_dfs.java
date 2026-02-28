import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class _imp_03_cycleDetection_dfs {
    
    public static boolean hasCycle=false;

    public static class Edge{
        int s;
        int d;
        Edge(int s,int d){
            this.s=s;
            this.d=d;
        }
    public static class pair{
        // int ver;
        // int parent;
        // public pair(int v,int p){
        //     this.ver=v;
        //     this.parent=p;
        // }
    }
    
    }
    public static void DFS(List<Edge>[] edge,int v,int source,int parent,boolean []visited){
        
        System.out.print(source+"\t");
        visited[source]=true;

        for(Edge ed : edge[source]){
            if(visited[ed.d]==true && ed.d != parent){
                hasCycle=true;
                return;
            }
            else if(!visited[ed.d]){
                DFS(edge, v, ed.d, source, visited);
            }
        }
        

        
      
       

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter nubmber of vertex: ");
        int v=sc.nextInt();
        System.out.print("Enter edge:");
        int e=sc.nextInt();
        List<Edge>[] edge=new ArrayList[v];

        for(int i=0;i<v;i++){
            edge[i]=new ArrayList<>();
        }
        System.out.println("Enter the edges:(source destination)");
        for(int i=0;i<e;i++){
            int s=sc.nextInt();
            int ed=sc.nextInt();
          edge[s].add(new Edge(s, ed));
           edge[ed].add(new Edge(ed, s));

        }
        System.out.println("Enter source: ");
        int source=sc.nextInt();
        boolean visited[]=new boolean[v];
        DFS(edge,v,source,-1,visited);
        System.out.println();
         if(hasCycle){
            System.out.println("cycle is there");
        }
        else{
            System.out.println("No cyle");
        }
        sc.close();

    }
}
