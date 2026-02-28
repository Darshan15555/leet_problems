import java.util.*;

public class _imp_01_levelPrint {
    
    public static class Edge{
        int s;
        int d;
        Edge(int s,int d){
            this.s=s;
            this.d=d;
        }
    }
    public static void BFS(List<Edge>[] edge,int v,int source){
        boolean visited[]=new boolean[v];
        Queue<Integer> q=new LinkedList<>();
        q.add(source);
        int level=0;
        while(!q.isEmpty()){
            level++;
            int size=q.size();
            
           for(int i=0;i<size;i++){
                int vertex=q.poll();
                if(visited[vertex]) continue;
                System.out.print(vertex+"\t");
                visited[vertex]=true;
                for(Edge eg : edge[vertex]){
                    if(!visited[eg.d]){
                        q.add(eg.d);
                    }
                }
           }
            System.out.println();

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
        BFS(edge,v,source);

    }
}
