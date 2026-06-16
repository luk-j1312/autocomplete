import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;

import java.util.Arrays;
import java.util.Comparator;

public class Autocomplete {

    //  instance variable for array of Terms (see main for feeding files)
    private final Term[] terms;

    //  Initializes the data structure from the given array of terms.
    public Autocomplete(Term[] terms) {
        if (terms == null) {
            throw new IllegalArgumentException("Array of terms is null.");
        }

        //  defensive copy because Term is immutable
        this.terms = new Term[terms.length];
        for (int i = 0; i < terms.length; i++) {
            if (terms[i] == null) {
                throw new IllegalArgumentException("Term at index " + i +
                                                           " is null.");
            }

            //  defensive copy
            this.terms[i] = terms[i];
        }

        //  sort queries lexiconographically
        Arrays.sort(this.terms);
    }

    //  Returns all terms that start with the given prefix,
    //  in descending order of weight.
    public Term[] allMatches(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix argument is null.");
        }

        int r = prefix.length();
        Comparator<Term> comp = Term.byPrefixOrder(r);
        Term key = new Term(prefix, 0);    //  only need query

        int first = BinarySearchDeluxe.firstIndexOf(terms, key, comp);
        if (first == -1) return new Term[0];    //  no matches found
        int last = BinarySearchDeluxe.lastIndexOf(terms, key, comp);

        int same = last - first + 1;
        Term[] results = new Term[same];
        for (int i = 0; i < same; i++) {
            results[i] = terms[first + i];
        }

        Arrays.sort(results, Term.byReverseWeightOrder());

        return results;
    }

    //  Returns the number of terms that start with the given prefix.
    public int numberOfMatches(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix argument is null.");
        }

        int r = prefix.length();
        Comparator<Term> comp = Term.byPrefixOrder(r);
        Term key = new Term(prefix, 0);    //  only need query

        int first = BinarySearchDeluxe.firstIndexOf(terms, key, comp);
        if (first == -1) return 0;    //  terms doesn't contain key
        int last = BinarySearchDeluxe.lastIndexOf(terms, key, comp);

        return last - first + 1;
    }


    //  unit testing
    public static void main(String[] args) {

        //  read in the terms from a file
        String filename = args[0];
        In in = new In(filename);
        int n = in.readInt();
        Term[] terms = new Term[n];
        for (int i = 0; i < n; i++) {
            long weight = in.readLong();           // read the next weight
            in.readChar();                         // scan past the tab
            String query = in.readLine();          // read the next query
            terms[i] = new Term(query, weight);    // construct the term
        }

        //  read in queries from standard input and print the top k matching terms
        int k = Integer.parseInt(args[1]);
        Autocomplete autocomplete = new Autocomplete(terms);
        while (StdIn.hasNextLine()) {
            String prefix = StdIn.readLine();
            Term[] results = autocomplete.allMatches(prefix);
            StdOut.printf("%d matches\n", autocomplete.numberOfMatches(prefix));
            for (int i = 0; i < Math.min(k, results.length); i++)
                StdOut.println(results[i]);
        }
    }
}
