
public class TextInfo {

	private String words;
	private String[] arr;
	
	public TextInfo(String words)
	{
		this.words = words;
		arr = words.split("\\s");
	}
	
	public int numWords()
	{
		return arr.length;
	}
	
	public String longestWord()
	{
		String longest = "";
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i].length() > longest.length())
			{
				longest = arr[i];
			}
		}
		return longest;
	}
	
	public String shortestWord()
	{
		String shortest = arr[0];
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i].length() < shortest.length())
			{
				shortest = arr[i];
			}
		}
		return shortest;
	}
	
	public int averageWordLength()
	{
		double x = 0;
		for(int i = 0; i < arr.length; i++)
		{
			x += arr[i].length();
		}
		return (int)(Math.round(x/arr.length));
	}
	
	public Boolean find(String word)
	{
		for(int i = 0; i < arr.length; i++)
		{
			if(arr[i].indexOf(word) > -1)
			{
				return true;
			}
		}
		return false;
	}
	
}
