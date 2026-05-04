/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tp5;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.*;
import java.io.File;

public class Tp5 {
    public static void main(String[] args) throws Exception {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        // هنا نبني document جديد فارغ (مش parse ملف موجود)
        Document doc = builder.newDocument();

        // ===== الجذر <store> =====
        Element root = doc.createElement("store");
        doc.appendChild(root);

        // ===== المنتجات =====
        Element p1 = doc.createElement("product");
        p1.setAttribute("number", "p1");
        p1.setAttribute("label", "notebook90");
        p1.setAttribute("UnitPrice", "100");
        root.appendChild(p1);

        Element p2 = doc.createElement("product");
        p2.setAttribute("number", "p2");
        p2.setAttribute("label", "notebook120");
        p2.setAttribute("UnitPrice", "300");
        root.appendChild(p2);

        Element p3 = doc.createElement("product");
        p3.setAttribute("number", "p3");
        p3.setAttribute("label", "pen-bic");
        p3.setAttribute("UnitPrice", "30");
        root.appendChild(p3);

        // ===== الفاتورة الأولى =====
        Element inv1 = doc.createElement("invoice");
        inv1.setAttribute("totalPrice", "690");
        root.appendChild(inv1);

        Element sp1 = doc.createElement("soldProduct");
        sp1.setAttribute("Refp", "p3");
        sp1.setAttribute("Quantity", "3");
        inv1.appendChild(sp1);

        Element sp2 = doc.createElement("soldProduct");
        sp2.setAttribute("Refp", "p2");
        sp2.setAttribute("Quantity", "2");
        inv1.appendChild(sp2);

        // ===== الفاتورة الثانية =====
        Element inv2 = doc.createElement("invoice");
        inv2.setAttribute("totalPrice", "360");
        root.appendChild(inv2);

        Element sp3 = doc.createElement("soldProduct");
        sp3.setAttribute("Refp", "p1");
        sp3.setAttribute("Quantity", "3");
        inv2.appendChild(sp3);

        Element sp4 = doc.createElement("soldProduct");
        sp4.setAttribute("Refp", "p3");
        sp4.setAttribute("Quantity", "2");
        inv2.appendChild(sp4);

        // ===== حفظ النتيجة =====
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer trans = tf.newTransformer();
        // إضافة indentation للتنسيق
        trans.setOutputProperty(OutputKeys.INDENT, "yes");

        DOMSource source = new DOMSource(doc);

        // في الـ Console
        StreamResult console = new StreamResult(System.out);
        trans.transform(source, console);

        // في ملف store.xml
        StreamResult file = new StreamResult(new File("store.xml"));
        trans.transform(source, file);

        System.out.println("\nFile saved successfully!");
    }
}