/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class BSTTitikApi {

    private NodeBST root;

    public BSTTitikApi() {
        this.root = null;
    }

    public void insert(TitikApi data) {
        root = insertRec(root, data);
    }

    private NodeBST insertRec(NodeBST root, TitikApi data) {
        if (root == null) {
            root = new NodeBST(data);
            return root;
        }
        if (data.getId().compareTo(root.data.getId()) < 0) {
            root.left = insertRec(root.left, data);
        } else if (data.getId().compareTo(root.data.getId()) > 0) {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    public TitikApi search(String id) {
        NodeBST res = searchRec(root, id);
        return res != null ? res.data : null;
    }

    private NodeBST searchRec(NodeBST root, String id) {
        if (root == null || root.data.getId().equals(id)) {
            return root;
        }
        if (root.data.getId().compareTo(id) > 0) {
            return searchRec(root.left, id);
        }
        return searchRec(root.right, id);
    }

    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(NodeBST root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.println(root.data.toString());
            inorderRec(root.right);
        }
    }

    // === LETAKKAN preorder & postorder DI SINI ===
    public void preorder() {
        preorderRec(root);
    }

    private void preorderRec(NodeBST root) {
        if (root != null) {
            System.out.println(root.data.toString());
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    public void postorder() {
        postorderRec(root);
    }

    private void postorderRec(NodeBST root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.println(root.data.toString());
        }
    }

    public TitikApi min() {
        if (root == null) {
            return null;
        }
        NodeBST curr = root;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr.data;
    }

    public TitikApi max() {
        if (root == null) {
            return null;
        }
        NodeBST curr = root;
        while (curr.right != null) {
            curr = curr.right;
        }
        return curr.data;
    }
}