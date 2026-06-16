import java.util.Arrays;
import java.util.Comparator;

public class Term implements Comparable<Term> {

    //  immutable data type Term contains String query instance variable
    private final String query;

    //  Term contains long weight (non-negative) instance variable
    private final long weight;

    //  Initializes a term with the given query string and weight.
    public Term(String query, long weight) {
        if (query == null || weight < 0) {
            throw new IllegalArgumentException("query cannot be null, and "
                                                       + "weight cannot be "
                                                       + "negative.");
        }

        this.query = query;
        this.weight = weight;
    }


    //  Compares the two terms in descending order by weight.
    public static Comparator<Term> byReverseWeightOrder() {
        return new ReverseWeightOrder();
    }

    private static class ReverseWeightOrder implements Comparator<Term> {
        public int compare(Term w1, Term w2) {

            //  switch ordering of w2 and w1 to get descending order
            return Long.compare(w2.weight, w1.weight);
        }
    }


    //  Compares the two terms in lexicographic order,
    //  but using only the first r characters of each query.
    public static Comparator<Term> byPrefixOrder(int r) {
        if (r < 0) {
            throw new IllegalArgumentException("r cannot be negative.");
        }

        return new PrefixOrder(r);
    }

    private static class PrefixOrder implements Comparator<Term> {

        //  immutable instance variable
        private final int r;

        //  constructor saves argument r as an instance variable
        public PrefixOrder(int r) {
            this.r = r;
        }

        public int compare(Term t1, Term t2) {
            String s1 = t1.query;
            String s2 = t2.query;
            if (s1.equals(s2)) return 0;

            int l1 = s1.length();
            int l2 = s2.length();
            int min = Math.min(r, Math.min(l1, l2));

            for (int i = 0; i < min; i++) {
                char c1 = s1.charAt(i);
                char c2 = s2.charAt(i);

                if (c1 < c2) return -1;
                else if (c1 > c2) return 1;
            }

            if (l1 >= r && l2 >= r) return 0;
            if (l1 < r && l2 < r) return Integer.compare(l1, l2);

            if (l1 < r) return -1;
            else return 1;
        }
    }


    //  Compares the two terms in lexicographic order by query.
    public int compareTo(Term that) {
        return this.query.compareTo(that.query);
    }

    //  Returns a string representation of this term in the following format:
    //  the weight, followed by a tab, followed by the query.
    public String toString() {
        String result = "" + weight + "\t" + query;
        return result;
    }

    //  unit testing
    public static void main(String[] args) {

        //  some simple (albeit unrealistic) examples to test out
        Term a = new Term("abcdef", 20);
        Term b = new Term("abcxyz", 25);
        Term c = new Term("uvwdef", 12);
        Term d = new Term("abcdef", 40);
        Term e = new Term("ab", 10);

        System.out.println("If all of the following equalities are true, then "
                                   + "the comparisons work as intended.");
        System.out.println();

        //  should be negative because the query of a is 'less'
        //  lexiconographically than that of b
        System.out.println(a.compareTo(b) + " < 0");

        //  should be negative because the query of a is 'less'
        //  lexiconographically than that of c
        System.out.println(a.compareTo(c) + " < 0");

        //  should be negative because the query of b is 'less'
        //  lexiconographically than that of c
        System.out.println(b.compareTo(c) + " < 0");

        //  should be zero because the query of a is 'equal'
        //  lexiconographically to that of d
        System.out.println(a.compareTo(d) + " = 0");


        //  should print d, then b, then a, then c, then e because weights are
        //  sorted into descending order
        Term[] terms = { a, b, c, d, e };
        Arrays.sort(terms, Term.byReverseWeightOrder());
        for (Term t : terms) {
            System.out.println(t + " ");
        }
        System.out.println();


        //  compare first 3 chars of queries
        Comparator<Term> prefixComp1 = Term.byPrefixOrder(3);

        //  should be zero because first three chars of a and b are 'a', 'b',
        //  and 'c'
        System.out.println(prefixComp1.compare(a, b) + " = 0");

        //  should be positive because first chars of c and d are 'u' and 'a',
        //  respectively, so is considered 'greater'
        System.out.println(prefixComp1.compare(c, d) + " > 0");
        System.out.println();


        //  compare first 4 chars of queries
        Comparator<Term> prefixComp2 = Term.byPrefixOrder(4);

        //  should be positive because e is shorter than a and all of its chars
        //  equal the first chars of a
        System.out.println(prefixComp2.compare(a, e) + " > 0");

        //  should be zero because first 4 repsective chars of a and d are the
        //  same
        System.out.println(prefixComp2.compare(a, d) + " = 0");
        System.out.println();
    }

}
