public class Tree {
    private Stack<TreeNode> stack = new Stack();
    private class TreeNode{
        public TreeNode(Patient pat){patient = pat;}
        public Patient patient;
        public TreeNode left, right;
    }
    private TreeNode root;

    public Tree(){root = null;}

    public void add(Patient pat){
        root = addNode(root, new TreeNode(pat));
    }

    public Patient find(PatientIdentity id){
        TreeNode foundNode = findNode(root, id);
        if (foundNode != null){
            return foundNode.patient;
        }
        else {
            return null;
        }
    }

    private void printTree(TreeNode root){
        if (root != null){
            printTree(root.left);
            System.out.println(root.patient.toString());
            printTree(root.right);
        }
    }

    abstract public class callBack{
        abstract public void action(Patient pat );
    }

    public class PrintCallBack extends callBack {
        public void action(Patient pat){
            System.out.println(pat.toString());
        }
    }

    private TreeNode addNode(TreeNode root, TreeNode newNode){
        if (root == null){ return newNode;}
        else{
            if (newNode.patient.getIdentity().isLessThan(root.patient.getIdentity())){
                root.left = addNode(root.left, newNode);
            }
            else{
                root.right = addNode(root.right, newNode);
            }
            return root;
        }
    }


    private TreeNode findNode(TreeNode root, PatientIdentity id){
        if (root == null){
            return null;
        }
        else {
            if(root.patient.getIdentity().match(id)){
                return root;
            }
            else{
                if(id.isLessThan(root.patient.getIdentity())){
                    return findNode(root.left, id);
                }
                else{
                    return findNode(root.right, id);
                }
            }
        }
    }

    //Finds left most node (Aka, least value node)
    private void findLeftMost(TreeNode startingNode, Stack<TreeNode> stack){
        TreeNode current = startingNode;
        while(current != null){
            stack.push(current);
            current = current.left;
        }
    }

    //Restarts iterator
    public void init(){
        stack.empty();
        findLeftMost(root, stack);
    }

    public Patient next(){
        TreeNode node = stack.pop();
        if (node!= null && node.right != null){
            findLeftMost(root.right, stack);
        }

        if(node!= null){
          return node.patient;
        }
        else{
            return null;
        }
    }
}
