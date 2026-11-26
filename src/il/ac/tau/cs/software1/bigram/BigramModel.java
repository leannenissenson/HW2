package il.ac.tau.cs.software1.bigram;

<<<<<<< HEAD
=======
/* imported BufferWriter, Buffereader, FileWriter and FileReader */
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;

>>>>>>> b8c9bf1 (First commit)
import java.io.IOException;
import java.util.Locale;

public class BigramModel {
    public static final int MAX_VOCABULARY_SIZE = 14500;
    public static final String VOC_FILE_SUFFIX = ".voc";
    public static final String COUNTS_FILE_SUFFIX = ".counts";
    public static final String SOME_NUM = "some_num";
    public static final int ELEMENT_NOT_FOUND = -1;

    String[] mVocabulary;
    int[][] mBigramCounts;

    // DO NOT CHANGE THIS !!!
    public void initModel(String fileName) throws IOException {
        mVocabulary = buildVocabularyIndex(fileName);
        mBigramCounts = buildCountsArray(fileName, mVocabulary);
    }

<<<<<<< HEAD
    ///////////////////////////////////////////////////////////////////////////
    // Helper methods - already implemented for you. Use them!
    ///////////////////////////////////////////////////////////////////////////
=======
    /////////////////////////////////////////////////////////////////////////
    // Helper methods - already implemented for you. Use them!
    /////////////////////////////////////////////////////////////////////////
>>>>>>> b8c9bf1 (First commit)

    /*
     * Converts a single token (a whitespace-free piece of text from the file)
     * into the form in which it is stored in the vocabulary:
<<<<<<< HEAD
     *   - a token with at least one English letter  -> the token in lowercase
     *   - a token made only of digits (an integer)  -> SOME_NUM
     *   - anything else is not a legal word         -> null
=======
     * - a token with at least one English letter -> the token in lowercase
     * - a token made only of digits (an integer) -> SOME_NUM
     * - anything else is not a legal word -> null
>>>>>>> b8c9bf1 (First commit)
     *
     * @pre: token != null
     */
    public static String normalizeWord(String token) {
        boolean hasLetter = false;
        boolean allDigits = !token.isEmpty();
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                hasLetter = true;
            }
            if (c < '0' || c > '9') {
                allDigits = false;
            }
        }
        if (hasLetter) {
            return token.toLowerCase(Locale.ROOT);
        }
        if (allDigits) {
            return SOME_NUM;
        }
        return null;
    }

    /*
     * @pre: vocabulary != null
<<<<<<< HEAD
=======
     * 
>>>>>>> b8c9bf1 (First commit)
     * @post: $ret = the index of word in vocabulary, or ELEMENT_NOT_FOUND if
     * word is null or does not appear in it
     */
    public static int findIndex(String[] vocabulary, String word) {
        if (word == null) {
            return ELEMENT_NOT_FOUND;
        }
        for (int i = 0; i < vocabulary.length; i++) {
            if (word.equals(vocabulary[i])) {
                return i;
            }
        }
        return ELEMENT_NOT_FOUND;
    }

<<<<<<< HEAD
    ///////////////////////////////////////////////////////////////////////////
    // Questions 1 - 5: implement these
    ///////////////////////////////////////////////////////////////////////////

    /*
     * @post: mVocabulary = prev(mVocabulary)
     * @post: mBigramCounts = prev(mBigramCounts)
     */
    public String[] buildVocabularyIndex(String fileName) throws IOException { // Question 1
        // TODO: implement
        return null;
=======
    /////////////////////////////////////////////////////////////////////////
    // Questions 1 - 5: implement these
    /////////////////////////////////////////////////////////////////////////

    public boolean hasWord(String[] vocabulary, String word) {
        for (int i = 0; i < vocabulary.length; i++) {
            if (word.equals(vocabulary[i])) {
                return true;
            }
        }
        return false;
>>>>>>> b8c9bf1 (First commit)
    }

    /*
     * @post: mVocabulary = prev(mVocabulary)
<<<<<<< HEAD
     * @post: mBigramCounts = prev(mBigramCounts)
     */
    public int[][] buildCountsArray(String fileName, String[] vocabulary) throws IOException { // Question 2
        // TODO: implement
        return null;
=======
     * 
     * @post: mBigramCounts = prev(mBigramCounts)
     */
    public String[] buildVocabularyIndex(String fileName) throws IOException { // Question 1
        /* MAX_VOCABULARY_SIZE */

        String[] vocabulary = new String[MAX_VOCABULARY_SIZE];

        int vocabularyLength = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            boolean is_at_max = false;

            while ((line = reader.readLine()) != null && !is_at_max) {
                String[] words = line.trim().split("\\s+");

                for (String word : words) {
                    if (!word.isEmpty() && !is_at_max) {
                        String normal_token = normalizeWord(word);
                        if (normal_token != null
                                && !(normal_token.equals("some_num"))
                                && !(hasWord(vocabulary, normal_token))
                                && !(is_at_max)) {
                            vocabulary[vocabularyLength] = normal_token;
                            vocabularyLength++;
                            if (vocabularyLength >= MAX_VOCABULARY_SIZE) {
                                is_at_max = true;
                            }
                        }
                    }
                }
            }
        }

        String[] vocabularyCompact = new String[vocabularyLength];

        for (int i = 0; i < vocabularyLength; i++) {
            vocabularyCompact[i] = vocabulary[i];

        }

        return vocabularyCompact;

    }

    /*
     * @post: mVocabulary = prev(mVocabulary)
     * 
     * @post: mBigramCounts = prev(mBigramCounts)
     */
    public int[][] buildCountsArray(String fileName, String[] vocabulary) throws IOException { // Question 2

        int[][] CountsArray = new int[vocabulary.length][vocabulary.length];

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] words = line.trim().split("\\s+");

                for (int i = 0; i < words.length - 1; i++) {
                    if (!words[i].isEmpty()) {
                        String token1 = normalizeWord(words[i]);
                        String token2 = normalizeWord(words[i + 1]);

                        int TokenIndex1 = findIndex(vocabulary, token1);
                        int TokenIndex2 = findIndex(vocabulary, token2);

                        if (TokenIndex1 != ELEMENT_NOT_FOUND && TokenIndex2 != ELEMENT_NOT_FOUND) {
                            CountsArray[TokenIndex1][TokenIndex2] = CountsArray[TokenIndex1][TokenIndex2] + 1;
                        }
                    }
                }
            }
        }

        return CountsArray;
>>>>>>> b8c9bf1 (First commit)
    }

    /*
     * @pre: the method initModel was called (the language model is initialized)
<<<<<<< HEAD
     * @pre: fileName is a legal file path
     */
    public void saveModel(String fileName) throws IOException { // Question 3
        // TODO: implement
=======
     * 
     * @pre: fileName is a legal file path
     */
    public void saveModel(String fileName) throws IOException { // Question 3
        String VocFile = fileName + VOC_FILE_SUFFIX;
        String CountsFile = fileName + COUNTS_FILE_SUFFIX;
        try (BufferedWriter VocWriter = new BufferedWriter(new FileWriter(VocFile))) {
            try (BufferedWriter CountsWriter = new BufferedWriter(new FileWriter(CountsFile))) {

                VocWriter.write(mVocabulary.length + " words\n");

                for (int i = 0; i < mVocabulary.length; i++) {
                    VocWriter.write(i + "," + mVocabulary[i] + "\n");
                }

                for (int i1 = 0; i1 < mVocabulary.length; i1++) {
                    for (int i2 = 0; i2 < mVocabulary.length; i2++) {
                        if (mBigramCounts[i1][i2] != 0) {
                            CountsWriter.write(i1 + "," + i2 + ":" + mBigramCounts[i1][i2] + "\n");
                        }
                    }
                }

            }
        }
>>>>>>> b8c9bf1 (First commit)
    }

    /*
     * @pre: fileName is a legal file path
     */
    public void loadModel(String fileName) throws IOException { // Question 4
<<<<<<< HEAD
        // TODO: implement
=======

        String[] Vocabulary = new String[0];
        int[][] CountsArray = new int[0][0];

        String VocFile = fileName + VOC_FILE_SUFFIX;
        String CountsFile = fileName + COUNTS_FILE_SUFFIX;

        try (BufferedReader VocReader = new BufferedReader(new FileReader(VocFile))) {
            try (BufferedReader CountsReader = new BufferedReader(new FileReader(CountsFile))) {
                String lineVoc;
                String lineCount;

                int time = 0;
                while ((lineVoc = VocReader.readLine()) != null) {
                    if (time != 0) {
                        int comma = lineVoc.indexOf(",");
                        int index = Integer.parseInt(lineVoc.substring(0, comma));
                        String word = lineVoc.substring(comma + 1);
                        Vocabulary[index] = word;
                    } else {
                        int _words = lineVoc.indexOf(" words");
                        int WordsNum = Integer.parseInt(lineVoc.substring(0, _words));
                        Vocabulary = new String[WordsNum];
                        time = 1;
                    } /* This is the number of words! */

                }

                CountsArray = new int[Vocabulary.length][Vocabulary.length];
                while ((lineCount = CountsReader.readLine()) != null) {
                    int comma = lineCount.indexOf(",");
                    int colon = lineCount.indexOf(":");

                    int i = Integer.parseInt(lineCount.substring(0, comma));
                    int j = Integer.parseInt(lineCount.substring(comma + 1, colon));

                    int value = Integer.parseInt(lineCount.substring(colon + 1));

                    CountsArray[i][j] = value;

                }
            }
        }

        mVocabulary = Vocabulary;
        mBigramCounts = CountsArray;

>>>>>>> b8c9bf1 (First commit)
    }

    /*
     * @pre: sentence is in lowercase
<<<<<<< HEAD
     * @pre: the method initModel was called (the language model is initialized)
     * @pre: each two words in the sentence are separated with a single space
     * @post: if sentence is probable, according to the model, $ret = true, else, $ret = false
     */
    public boolean isLegalSentence(String sentence) { // Question 5
        // TODO: implement
        return false;
    }

    ///////////////////////////////////////////////////////////////////////////
    // Queries on the model - already implemented for you.
    // They start working once Questions 1 - 2 are done.
    ///////////////////////////////////////////////////////////////////////////

    /*
     * @pre: word is in lowercase
     * @pre: the method initModel was called (the language model is initialized)
     * @post: $ret = -1 if word is not in vocabulary, otherwise $ret = the index of word in vocabulary
=======
     * 
     * @pre: the method initModel was called (the language model is initialized)
     * 
     * @pre: each two words in the sentence are separated with a single space
     * 
     * @post: if sentence is probable, according to the model, $ret = true, else,
     * $ret = false
     */
    public boolean isLegalSentence(String sentence) { // Question 5
        String[] Words = sentence.split("\\s+");
        for (int i = 0; i < Words.length - 1; i++) {

            String token1 = Words[i];
            String token2 = Words[i + 1];

            int TokenIndex1 = findIndex(mVocabulary, token1);
            int TokenIndex2 = findIndex(mVocabulary, token2);

            if (TokenIndex1 == ELEMENT_NOT_FOUND | TokenIndex2 == ELEMENT_NOT_FOUND) {
                return false;
            } else {
                if (mBigramCounts[TokenIndex1][TokenIndex2] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /////////////////////////////////////////////////////////////////////////
    // Queries on the model - already implemented for you.
    // They start working once Questions 1 - 2 are done.
    /////////////////////////////////////////////////////////////////////////

    /*
     * @pre: word is in lowercase
     * 
     * @pre: the method initModel was called (the language model is initialized)
     * 
     * @post: $ret = -1 if word is not in vocabulary, otherwise $ret = the index of
     * word in vocabulary
>>>>>>> b8c9bf1 (First commit)
     */
    public int getWordIndex(String word) {
        return findIndex(mVocabulary, word);
    }

    /*
     * @pre: word1, word2 are in lowercase
<<<<<<< HEAD
     * @pre: the method initModel was called (the language model is initialized)
     * @post: $ret = the count for the bigram <word1, word2>. if one of the words does not
=======
     * 
     * @pre: the method initModel was called (the language model is initialized)
     * 
     * @post: $ret = the count for the bigram <word1, word2>. if one of the words
     * does not
>>>>>>> b8c9bf1 (First commit)
     * exist in the vocabulary, $ret = 0
     */
    public int getBigramCount(String word1, String word2) {
        int index1 = getWordIndex(word1);
        int index2 = getWordIndex(word2);
        if (index1 == ELEMENT_NOT_FOUND || index2 == ELEMENT_NOT_FOUND) {
            return 0;
        }
        return mBigramCounts[index1][index2];
    }

    /*
     * @pre: word is in lowercase, and is in mVocabulary
<<<<<<< HEAD
     * @pre: the method initModel was called (the language model is initialized)
     * @post: $ret = the word with the lowest vocabulary index that appears most frequently after word
=======
     * 
     * @pre: the method initModel was called (the language model is initialized)
     * 
     * @post: $ret = the word with the lowest vocabulary index that appears most
     * frequently after word
>>>>>>> b8c9bf1 (First commit)
     * (if a bigram starting with word was never seen, $ret will be null)
     */
    public String getMostFrequentProceeding(String word) {
        int[] row = mBigramCounts[getWordIndex(word)];
        int best = ELEMENT_NOT_FOUND;
        for (int i = 0; i < row.length; i++) {
            if (row[i] > 0 && (best == ELEMENT_NOT_FOUND || row[i] > row[best])) {
                best = i;
            }
        }
        return best == ELEMENT_NOT_FOUND ? null : mVocabulary[best];
    }

    /*
     * @pre: arr1.length = arr2.length
<<<<<<< HEAD
     * @post: if arr1 or arr2 are only filled with zeros, $ret = -1, otherwise calculates CosineSim
=======
     * 
     * @post: if arr1 or arr2 are only filled with zeros, $ret = -1, otherwise
     * calculates CosineSim
>>>>>>> b8c9bf1 (First commit)
     */
    public static double calcCosineSim(int[] arr1, int[] arr2) {
        double dot = 0;
        double norm1 = 0;
        double norm2 = 0;
        for (int i = 0; i < arr1.length; i++) {
            dot += (double) arr1[i] * arr2[i];
            norm1 += (double) arr1[i] * arr1[i];
            norm2 += (double) arr2[i] * arr2[i];
        }
        if (norm1 == 0 || norm2 == 0) {
            return -1;
        }
        return dot / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    /*
     * @pre: word is in vocabulary
<<<<<<< HEAD
     * @pre: the method initModel was called (the language model is initialized)
     * @post: $ret = w implies that w is the word with the largest cosineSimilarity(vector for word, vector for w)
=======
     * 
     * @pre: the method initModel was called (the language model is initialized)
     * 
     * @post: $ret = w implies that w is the word with the largest
     * cosineSimilarity(vector for word, vector for w)
>>>>>>> b8c9bf1 (First commit)
     * among all the other words in vocabulary (the lowest index wins a tie)
     */
    public String getClosestWord(String word) {
        int wordIndex = getWordIndex(word);
        int best = ELEMENT_NOT_FOUND;
        double bestSim = 0;
        for (int i = 0; i < mVocabulary.length; i++) {
            if (i == wordIndex) {
                continue;
            }
            double sim = calcCosineSim(mBigramCounts[wordIndex], mBigramCounts[i]);
            if (best == ELEMENT_NOT_FOUND || sim > bestSim) {
                best = i;
                bestSim = sim;
            }
        }
        // A vocabulary with a single word: the closest word is the word itself
        return best == ELEMENT_NOT_FOUND ? word : mVocabulary[best];
    }
<<<<<<< HEAD
=======

>>>>>>> b8c9bf1 (First commit)
}
