package org.example;

import java.io.*;
import java.util.*;

public class Question {
    String QuestionText, QuestionID, QuestionAnswerChoiceA, QuestionAnswerChoiceB, QuestionAnswerChoiceC, QuestionAnswerChoiceD, AImage, QImage, Answer, Rationale, Assessment;
    Test Test;
    Domain Domain;
    Skill Skill;
    Difficulty Difficulty;

    static String[] questionsInBlueBook = {"0045c234", "010fa3f0", "014b3394", "0198240a", "01a32c84", "0240d11c", "02848335", "02913383", "03c9f327", "03e5cf33", "08be6347", "0a04cac5", "0a114526", "0acc26b2", "0b96fa93", "0d3ebdce", "0dba14e6", "0ed8f24f", "0ee67e09", "0fab0c90", "114bbce6", "123bd312", "1281dfd5", "129089b5", "13f36b03", "1455b754", "145d5ca7", "14b7dced", "15d6d837", "16025337", "166efaa2", "1684b237", "17e49403", "17ec916d", "188f7e3c", "194dd448", "1a8126aa", "1ad04ea0", "1b97cce9", "1b9b29f1", "1ba5ad7a", "1c65db8f", "1c69ff20", "1ccfcea4", "1ee4485c", "1ee7b429", "1f2d6173", "1f3be847", "1f8cd95f", "1fa751f1", "1fbf276a", "20583752", "213a25d1", "21d95d1d", "224428ac", "24014c3f", "25176ff8", "267a13e2", "273c2f12", "28dfc05a", "29ae4d48", "29c9be28", "29f5c8c2", "2aaee77f", "2b512e65", "2b89bfe5", "2c49940e", "2c4cd76d", "2c61e0b9", "2c7dced2", "2d77660e", "2dd1b8bf", "2e8ab360", "2ee50d41", "2ef8e367", "2fd05c15", "303537cf", "3067723b", "3118ca93", "31d0bd9a", "3233c162", "329255db", "3543e6e2", "3566120b", "3595a991", "35ae047d", "37e15265", "39857700", "39ac6498", "39ccb463", "39de2206", "3a1f02b0", "3a35ddd1", "3a715eca", "3ae2638c", "3b02e88a", "3cc2eacc", "3d91c973", "3daf126e", "3e6ad72d", "3ec184af", "3ed5ebb4", "3f236877", "3f7f35ea", "3fc06a91", "403fb4e4", "420b82e2", "4223d4a6", "42e6cc83", "430d929a", "432b1ede", "435809d8", "441e2b9e", "441f0505", "44cc5f75", "4565a53c", "458b4a11", "479c7e82", "490b205f", "4974b053", "49bbe4d7", "4a85fea6", "4b99b481", "4ba99a6f", "4bed4658", "4c43bf61", "4c4db685", "4d1a9c0d", "4d2736f0", "4f2710ab", "4f9ee1dc", "4f9f8ea6", "4fa7e50e", "4fde4454", "50445680", "5105ca38", "512f0ac9", "5179fd36", "52b31d7b", "52b61716", "5336f2e4", "54057e3f", "5444db38", "54c1b2dd", "55df0275", "5632ffb4", "56770dda", "56b000d0", "570970cd", "571cf537", "57303718", "576b2c70", "57bcd0d6", "58281fc4", "5888712f", "59209b6d", "59a246dc", "5aae2475", "5b74feb9", "5bb7dc03", "5c58cec0", "5cc85f01", "5cf5c0d3", "5d122d45", "5d3177aa", "5d453dcc", "5e101c70", "5eda42a3", "5effa190", "601b9d18", "6036ad0e", "6081831f", "60917233", "60a4c088", "60c6b64d", "615f001e", "62120607", "627d93e3", "6351062d", "63a4fa29", "645fd11a", "64b6427a", "64cd7321", "6536183b", "6540a976", "660d50dc", "66bef967", "66c47028", "66fd248a", "683f66c9", "6977d22b", "69a6d050", "69d662af", "6a6bbac3", "6bc0ba75", "6c64a8f3", "6d247c13", "6d5ddea4", "6d883838", "6e071432", "6e193b19", "6e5bf3a8", "702eb7e3", "70538b9a", "70aacc03", "70ced8dc", "742fd8ba", "749f3334", "74ee7737", "757077f9", "7572131d", "75f49353", "775f3eb9", "783d1388", "78b265b2", "78b88c04", "79fe7550", "7a0d9031", "7a0e31ea", "7b4dde72", "7bc05fa2", "7c1e5880", "7d84fe2b", "7dab4d5d", "7f1df833", "7f293254", "7ffae38a", "800771e5", "81a3a607", "81af81d4", "825dc766", "827afb27", "82ec9628", "831b55ec", "835545cd", "83617355", "83687083", "8391a002", "84658166", "84a7fbca", "84b5125b", "84ece3f6", "85083d4d", "855247c7", "8584f3ce", "8622320e", "8634bf4a", "86b78078", "8772475b", "87d8a2ff", "886dc9f9", "8889d6e2", "8963273a", "89fbc3eb", "8a9d2f4e", "8af28416", "8d1ddd1b", "8df848c1", "8f3a200e", "8fe4f4ab", "911c7a87", "92c2564d", "92fe0ed7", "93665100", "9391b7cc", "940ff6f7", "9421ed62", "9452092c", "94978129", "94c54577", "94ca8ebd", "94cb8720", "94eb800d", "94f4eecb", "9502ec65", "95388117", "9551ef8b", "95f037ad", "96953201", "96c720af", "975eda7c", "97ab5669", "97e7bedc", "98364791", "983d33fa", "988c78eb", "9902d2de", "99183985", "995d55fd", "99fdf71c", "9aa5efc4", "9c35759f", "9c759a09", "9e2d4ef7", "9e34720b", "9e501aaf", "9e5ce27c", "9f737b2a", "9fe7aafa", "a0203977", "a064955f", "a06c434d", "a0b58ef0", "a153ad6a", "a204d618", "a2293b3f", "a2816c7f", "a318c1ef", "a3e87535", "a44c7bd4", "a4ca92fd", "a60b0004", "a6155e60", "a66f9b8d", "a68fd3e7", "a756aa95", "a773f069", "a7c85001", "a86c0b1b", "a8fa749a", "a95075c5", "a965c6ed", "aa7fc89b", "aaa3ee7c", "ab1f424a", "ab56a107", "abcd0005", "abcd0006", "abcd0009", "abcd0010", "ac285054", "ac5536c1", "acf454af", "ad046778", "ae439895", "af43b0bd", "af89fa02", "b0115ef6", "b15724fc", "b30a2613", "b369d54c", "b411eb09", "b470d853", "b4c6cff6", "b5b74c3f", "b5e9f3c2", "b622fb78", "b62cb782", "b7d51f84", "b7f79059", "b85c19ed", "b8eec031", "b93428a6", "baef99a5", "bcbcc43f", "be37d4ae", "be612a26", "be94c9fc", "c06af4d8", "c102f9b0", "c15069eb", "c188a397", "c228bd45", "c2c61e7d", "c40a1964", "c468db1c", "c4900368", "c5d39bc7", "c78620ba", "c83e0b43", "c843d63c", "c885c38b", "c889e52e", "c977cfcf", "ca5a3fb4", "cabe71d4", "cd2ce51f", "cd4b1a7e", "cdbbbf94", "ce81d0b7", "cebfb2c6", "cf3acc50", "cf46f239", "cf7491c1", "cf9a00e0", "cf9a3f34", "d0198544", "d073983d", "d102706f", "d2b81427", "d3104a68", "d3725911", "d563bf65", "d5d3ea31", "d69bc408", "d6dec50e", "d73a908a", "d7dccee7", "d8aa8ba2", "d91e5499", "d9d314d9", "d9dad012", "daaed806", "db24ecc9", "dba9eaf8", "dd087f31", "dd428136", "dd6a0326", "ddb77846", "df45f0eb", "df8caadd", "df91532e", "df9c5a1d", "e0656211", "e1504a2a", "e185a21f", "e1b00a70", "e1d5d5df", "e23f50b9", "e2d97f10", "e2eb70b9", "e35d481c", "e37b9e34", "e3b72630", "e3bbf2bf", "e41dfaab", "e56b66e5", "e76e74e8", "e7d37666", "e818241b", "e876e395", "e946a32e", "eb775f90", "ec3d7605", "eeb14722", "f0ae0da3", "f114cbf0", "f1631638", "f2250478", "f27559d4", "f2b3b53b", "f30a478e", "f39507a3", "f3f444bc", "f4166aae", "f61c22f3", "f653b273", "f6d1f735", "f735493e", "f773a56b", "f7d58b53", "f83f0aab", "f878693b", "f8ca5766", "f99847ed", "fa36d803", "fbb84fb0", "fc57d569", "fc95a352", "fcaff694", "fd24f48f", "feb1e6da", "ff1a2e5e", "52f9a246", "5d93c782", "174885f8", "f1747a6a", "f0773a55", "e9ed719f", "f04d40b2", "bef4b1c6", "43744269", "45df91ee", "0815a5af", "d4950429", "52b1700c", "0dd6227f", "2d54c272", "7ba694f3", "c0586eb5", "2875ba81", "8027db3f", "6d9e01a2", "b9835972", "f5aa5040", "66f03086", "87071893", "d2047497", "0536ad4f", "0eae6be1", "6d04c89d", "eaab8bc1", "68f2cbaf", "3c4ce699", "20722644", "88e13c8c", "a73a5c22", "3b4b5b1e", "94b48cbf", "7cd1c6db", "6105234d", "ba79f10f", "3918e8bc", "044c1cb7", "23dedddd", "11ccf3e1", "0e709a29", "67e866b5", "3a6ed720", "ce6b52d8", "620abf36", "038d87d7", "51c9d65f", "29ed5d39", "abcd0003", "b8a225ff", "03503d49", "7dbd46d9", "25e1cfed", "bba18ecb", "05bb1af9", "6011a3f8", "75012ee7", "f75bd744", "ffe862a3", "50f4cb9c", "190be2fc", "bbf9e5ce", "f7dbde16", "e7b6f0d1", "5207e508", "7760c516", "637022d2", "e336a1d2", "e9f4521a", "c048055c", "13e57f0a", "d94018fd", "cc6ccd71", "f1c81b3b", "895628b5", "bcb66188", "90bcaa61", "95ed0b69", "db422e7f", "249d3f80", "252a3b3a", "9b5b23fc", "841ef26c", "916ffe9b", "77c0cced", "c841e8e8", "2e511919", "b5c43226", "2cdefcb1", "a0cacec1", "a4d6fbec", "a396ed75", "8339793c", "7cb3a8ee", "4de87c9a", "beb86a0c", "fd65f47f", "317e80f9", "a9039591", "c9f8d1e9", "575f1e12", "c307283c", "0aaef7aa", "e470e19d", "f02b4509", "9f6f96ff", "901c3215", "ffb371f5", "70482e20", "5a7ab8e8", "686b7cad", "3e9eaffc", "abcd0007", "541bef2f", "f811d345", "c178d4da", "3b225698", "cc7ffe02", "158591f0", "f2d60b99", "b3abf40f", "3008cfc3", "42f8e4b4", "abcd0008", "d6456c7a", "a309803e", "45a534d0", "104bff62", "4dd4efcf", "70d9516e", "10c448d6", "2f0a43b2", "0bb39de4", "f5c3e3b8", "d3b9c8d8", "84e5e36c", "1e562f24", "6a87902f", "a775af14", "3726e079", "56dc8045", "58171b5e", "adb0c96c", "ee857afb", "548a4929", "e5c57163", "f46139df", "f1c1e971", "752055d1", "d0a53ef5", "fbb96bb1", "29c177e6", "93779b53", "349a5bc1", "86636d8f", "0d391910", "3ea87153", "f547a8b1", "b8cbe394", "433184f1", "4acd05cd", "cf0d3050", "02b02213", "b8c4a1cd", "cfe67646", "5f3ee607", "d8ace155", "3a9d60b2", "b4a6ed81", "4993b828", "48fb34c8", "cd358b89", "ae041e52", "83f2c3bf", "0d3f51dc", "e9fb7774", "0b332f00", "3c600337", "33e29881", "8490cc45", "abcd0011", "d135f4bf", "ba8ca563", "1853bb35", "d8539e09", "c3b116d7", "14360f84", "abcd0012", "ee7b1de1", "b7c74b73", "0e61101e", "ba0edc30", "03ff48d2", "8c5e6702", "f8a322d9", "0d685865", "55cfaf22", "d5f349b7", "fbb0ea7f", "9db5b5c1", "686b7244", "1f0b582e", "1bc11c4e", "da602115", "8f65cddc", "f7e39fe9", "1dd13816", "f2bbd43d", "7e5a3640", "db888cd6", "4eaf0a3a", "121dc44f", "b3c7ca1d", "2c6f214f", "8f0c82e2", "c9931030", "cc3e9528", "b82a943c", "273b7f37", "3c8fdc40", "820d7a73", "cc2601cb", "447fa970", "76670c80", "9d0396d4", "499cb491", "de362c2f", "afa3c48b", "eccbf957", "d230e963", "4626102e", "768b2425", "c8bf5313", "ad376f1a", "2cf7f039", "9f3cb472", "bf4a8b6a", "2cd6b22d", "e80d62c6", "affb2315", "ebf8d2b7", "8baf2118", "44076c7d", "0cadb20e", "2adbf1b1", "01682aa5", "69f6717f", "2d1614a1", "7d5d1b32", "3d73a58b", "ebb717ab", "2a59eb45", "ffdbcad4", "9cb9beec", "4d037075", "2c05d312", "76c73dbf", "f243c383", "92f812bb", "520c8177", "8bf3f67a", "43236565", "aeaba0b6", "0adbe034", "c256b723", "c3d65f93", "c41e5688", "24016dee", "d7c8ba0b", "3d7d7534", "a04190b7", "dc77e0dc", "aa95fb33", "40f2e601", "4b7bb316", "c9417793", "244ff6c4", "967ef685", "e50afdd3", "48f83c34", "d41cf4d3", "ca4ee54e", "3f8d5876", "79e6ec70", "c943acba", "c141366d", "83fb222d", "361f97c7", "33e4af6b", "cdec4c87", "f52123e0", "4b06557b", "94ff3e2d", "979b0b8d", "9e5863bd", "bc638f2d", "a4ed5285", "bbb0359a", "30a07668", "c3d78831", "161126cf", "51f26ce8", "498d6795", "379ffefb", "6c5c2a81", "9bedc4a0", "dd875c97", "b00ad7f2", "0c541d87", "4dc5c6f9", "4fb8a648", "9aaf7786", "69f609b2", "e86a06fe", "74473be4", "36fd6752", "09d21d79", "415ab1d2", "694b7fce", "5267c3c7", "196e8e6e", "c2e7fa6d", "2e8027b0", "7270d642", "6fa1dc0f", "bdb0aa23", "5518885d", "97631565", "baca4a4c", "bf704c34", "7a4475df", "482a445b", "c19d1fb0", "0380bbdc", "53487897", "6bdcac03", "6c9444cd", "e4b4e9ea", "fb866265", "1bf809b5", "88867d37", "adae6543", "821e724e", "54cb53cf", "a38c0183", "4e375d1f", "bd9eb2b5", "8784bc84", "a456f28c", "51aabd93", "c99d154a", "1006cad7", "7399c3b0", "aacc834b", "842cec4d", "dd3a910a", "c1eead73", "9fc31513", "2ecce641", "1fc4f47b", "ebd457f4", "f28944ff", "ae33e0a1", "e0f59119", "44b2b894", "e723bd67", "9a216c0f", "56e373b3", "b434e103", "d9733ed9", "1f0966db", "95d1c344", "4b0c156b", "9551cd91", "a267bd29", "9f70fd47", "3f5a3602", "3a84f885", "358f18bc", "0393ba15", "6e7ae9fc", "e438ec3f", "4aaa9c42", "59352689", "02060533", "0acfddb5", "95eeeb5b"};

    public Question(String Assessment, Test Test, Domain Domain, Skill Skill, Difficulty Difficulty, String QuestionText, String QuestionID, String QuestionAnswerChoiceA, String QuestionAnswerChoiceB, String QuestionAnswerChoiceC, String QuestionAnswerChoiceD, String QImage, String AImage, String Answer, String Rationale) {
        this.Assessment = Assessment;
        this.Test = Test;
        this.Domain = Domain;
        this.Skill = Skill;
        this.Difficulty = Difficulty;
        this.QuestionText = QuestionText;
        this.QuestionID = QuestionID;
        this.QuestionAnswerChoiceA = QuestionAnswerChoiceA;
        this.QuestionAnswerChoiceB = QuestionAnswerChoiceB;
        this.QuestionAnswerChoiceC = QuestionAnswerChoiceC;
        this.QuestionAnswerChoiceD = QuestionAnswerChoiceD;
        this.QImage = QImage;
        this.AImage = AImage;
        this.Answer = Answer;
        this.Rationale = Rationale;
    }

    public Test getTest() {
        return Test;
    }

    public Domain getDomain() {
        return Domain;
    }

    public Skill getSkill() {
        return Skill;
    }

    public Difficulty getDifficulty() {
        return Difficulty;
    }

    public String getQuestionText() {
        return QuestionText;
    }

    public String getQuestionID() {
        return QuestionID;
    }

    public String getQuestionAnswerChoiceA() {
        return QuestionAnswerChoiceA;
    }

    public String getQuestionAnswerChoiceB() {
        return QuestionAnswerChoiceB;
    }

    public String getQuestionAnswerChoiceC() {
        return QuestionAnswerChoiceC;
    }

    public String getQuestionAnswerChoiceD() {
        return QuestionAnswerChoiceD;
    }

    public String getQImage() {
        return QImage;
    }

    public String getAImage() {
        return AImage;
    }

    public String getAnswer() {
        return Answer;
    }

    public String getRationale() {
        return Rationale;
    }

    public String getAssessment() {
        return Assessment;
    }

    public static void extractQuestions(ArrayList<Question> questions, String file) throws IOException {
        BufferedReader br;
        String line;

        br = new BufferedReader(new FileReader(file));
        br.readLine();

        while ((line = br.readLine()) != null) {
            try {
                String[] values = line.split("\\|");
                Test test = org.example.Test.parse(values[1]);
                Domain domain = org.example.Domain.parse(values[2]);
                Skill skill = org.example.Skill.parse(values[3]);
                Difficulty difficulty = org.example.Difficulty.parse(values[4]);
                questions.add(new Question(values[0], test, domain, skill, difficulty, values[5], values[6], values[7], values[8], values[9], values[10], values[11], values[12], values[13], values[14]));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("File read successfully");
        br.close();
    }

    private static ArrayList<Question> filter(ArrayList<Question> questions, Test test) {
        ArrayList<Question> sortedQuestions = new ArrayList<>();
        for (Question q : questions) {
            if (q.getTest() == test) {
                sortedQuestions.add(q);
            }
        }
        return sortedQuestions;
    }

    private static ArrayList<Question> filter(ArrayList<Question> questions, Domain domain) {
        ArrayList<Question> sortedQuestions = new ArrayList<>();
        for (Question q : questions) {
            if (q.getDomain() == domain) {
                sortedQuestions.add(q);
            }
        }
        return sortedQuestions;
    }

    private static ArrayList<Question> filter(ArrayList<Question> questions, Skill skill) {
        ArrayList<Question> sortedQuestions = new ArrayList<>();
        for (Question q : questions) {
            if (q.getSkill() == skill) {
                sortedQuestions.add(q);
            }
        }
        return sortedQuestions;
    }

    private static ArrayList<Question> filter(ArrayList<Question> questions, Difficulty difficulty) {
        ArrayList<Question> sortedQuestions = new ArrayList<>();
        for (Question q : questions) {
            if (q.getDifficulty() == difficulty) {
                sortedQuestions.add(q);
            }
        }
        return sortedQuestions;
    }

    private static ArrayList<Question> removeBlueBook(ArrayList<Question> questions) {
        Set<String> blueBookSet = new HashSet<>(Arrays.asList(questionsInBlueBook));
        ArrayList<Question> sortedQuestions = new ArrayList<>();
        for (Question q : questions) {
            if (!blueBookSet.contains(q.getQuestionID())) {
                sortedQuestions.add(q);
            }
        }
        return sortedQuestions;
    }

    private static ArrayList<Question> getUpTo(ArrayList<Question> questions, int n) {
        ArrayList<Question> selectedQuestions = new ArrayList<>();
        if (n > questions.size()) {
            Util.log("Attempting to get more than available questions. Getting up to largest possible size. Previous attempt: (" + n + "). New question size: (" + questions.size() + ").");
            n = questions.size();
        }
        for (int i = 0; i < n; i++) {
            selectedQuestions.add(questions.get(i));
        }
        return selectedQuestions;
    }

    private static ArrayList<Question> shuffleAndGet(ArrayList<Question> questions, int n) {
        Collections.shuffle(questions);
        return getUpTo(questions, n);
    }

    private static ArrayList<Question> filterAll(ArrayList<Question> questions, Test test, Domain domain, Skill skill, Difficulty difficulty, boolean ignoreBlueBook) {
        Set<String> blueBookSet = ignoreBlueBook ? new HashSet<>(Arrays.asList(questionsInBlueBook)) : null;
        ArrayList<Question> filtered = new ArrayList<>();
        for (Question q : questions) {
            if (test != null && q.getTest() != test) continue;
            if (domain != null && q.getDomain() != domain) continue;
            if (skill != null && q.getSkill() != skill) continue;
            if (difficulty != null && q.getDifficulty() != difficulty) continue;
            if (ignoreBlueBook && blueBookSet.contains(q.getQuestionID())) continue;
            filtered.add(q);
        }
        return filtered;
    }

    public static class Builder {
        private ArrayList<Question> questions;
        private Test test;
        private Domain domain;
        private Skill skill;
        private Difficulty difficulty;
        private int size = -1;
        private boolean ignoreBlueBook;
        private boolean toQuestionSet = false;

        public Builder(ArrayList<Question> questions) {
            this.questions = questions;
        }

        public Builder withTest(Test test) {
            this.test = test;
            return this;
        }

        public Builder withDomain(Domain domain) {
            this.domain = domain;
            return this;
        }

        public Builder withSkill(Skill skill) {
            this.skill = skill;
            return this;
        }

        public Builder withDifficulty(Difficulty difficulty) {
            this.difficulty = difficulty;
            return this;
        }

        public Builder withSize(int size) {
            this.size = size;
            return this;
        }

        public Builder ignoreBlueBook(boolean ignoreBlueBook) {
            this.ignoreBlueBook = ignoreBlueBook;
            return this;
        }


        public ArrayList<Question> build() {
            ArrayList<Question> filtered = Question.filterAll(questions, test, domain, skill, difficulty, ignoreBlueBook);
            if (size != -1) filtered = Question.shuffleAndGet(filtered, size);
            return filtered;
        }
    }

    public String toString(boolean image) {
        if (!image) {
            String[] arr = {QuestionID, Assessment, Test.toString(), Domain.toString(), Skill.toString(), Difficulty.toString(), QuestionText, QuestionID, QuestionAnswerChoiceA, QuestionAnswerChoiceB, QuestionAnswerChoiceC, QuestionAnswerChoiceD, Answer, Rationale};
            return Arrays.toString(arr);
        } else {
            String[] arr = {QuestionID, Assessment, Test.toString(), Domain.toString(), Skill.toString(), Difficulty.toString(), QuestionText, QuestionID, QuestionAnswerChoiceA, QuestionAnswerChoiceB, QuestionAnswerChoiceC, QuestionAnswerChoiceD, Answer, Rationale, QImage, AImage};
            return Arrays.toString(arr);
        }
    }
    public String toMetadata() {
            String[] arr = {QuestionID, Assessment, Test.toString(), Domain.toString(), Skill.toString(), Difficulty.toString()};
            return Arrays.toString(arr);
    }



}
