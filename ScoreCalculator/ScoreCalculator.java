package ScoreCalculator;

public class ScoreCalculator {

	public static void main(String[] args) {

		int mathScore = 79;
		int engScore = 89;

		int totalScore;
		double average;
		totalScore = mathScore + engScore;
		average = totalScore / 2;

		System.out.println("--- 成績單 ---");
		System.out.println("數學:" + mathScore + "分");
		System.out.println("英文:" + engScore + "分");
		System.out.println("----------------");
		System.out.println("總分:" + totalScore + "分");
		System.out.println("平均:" + average + "分");

		
	}

}
