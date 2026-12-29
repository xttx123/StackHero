package chinen.young.rect;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class CreateRect 
{
	private static final int MIN_X = 100;
	private static final int POSITION_COUNT = 200;

	public static int[] createRect()
	{
		return createRect(ThreadLocalRandom.current());
	}

	static int[] createRect(Random r)
	{
		int first = r.nextInt(POSITION_COUNT);
		int second = r.nextInt(POSITION_COUNT - 1);
		// 第二次抽取跳过已选坐标，保持所有有效端点组合等概率。
		if (second >= first) second++;
		return new int[] {MIN_X + Math.min(first, second), MIN_X + Math.max(first, second)};
	}
}
