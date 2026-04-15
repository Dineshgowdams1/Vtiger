package genericUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementation implements IRetryAnalyzer {
	
	int count = 1;
	int maxCount = 4;
	
	@Override
	public boolean retry(ITestResult result) {
		/*
		 * 1<=4 => true => retry 2=>4 => true => retry => 3=>4 => ture => retry 4=>4 true => retry  5<=4 false => stop
		 */
		while(count <= maxCount){
			count ++;
			return true;
		}// TODO Auto-generated method stub
		return false;
	}

}
