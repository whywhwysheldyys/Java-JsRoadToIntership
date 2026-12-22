public class Tasks {
    public static void main(String[] args) {
        Book book = new Book("Java Notes", 180);
        System.out.println(book.getTitle() + " -> short: " + book.isShort());
        book.setPages(-10);
        System.out.println("pages: " + book.getPages());
    }

    static class Book {
        private final String title;
        private int pages;

        Book(String title, int pages) {
            this.title = title;
            setPages(pages);
        }

        void setPages(int pages) {
            if (pages >= 0) {
                this.pages = pages;
            }
        }

        boolean isShort() {
            return pages < 200;
        }

        String getTitle() {
            return title;
        }

        int getPages() {
            return pages;
        }
    }
}