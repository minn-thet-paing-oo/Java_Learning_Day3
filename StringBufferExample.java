public class StringBufferExample {
    //inmutable string
    //tread safe
    public static void main(String[] args) {
        // Create a StringBuffer object
        StringBuffer stringBuffer = new StringBuffer("Hello");

        // Append a string to the StringBuffer
        stringBuffer.append(" World");
        System.out.println("After append: " + stringBuffer.toString());

        // Insert a string at a specific index
        stringBuffer.insert(5, ",");
        System.out.println("After insert: " + stringBuffer.toString());

        // Replace a portion of the StringBuffer
        stringBuffer.replace(7, 12, "Java");
        System.out.println("After replace: " + stringBuffer.toString());

        // Delete a portion of the StringBuffer
        stringBuffer.delete(5, 6);
        System.out.println("After delete: " + stringBuffer.toString());

        // Reverse the StringBuffer
        stringBuffer.reverse();
        System.out.println("After reverse: " + stringBuffer.toString());
    }
}