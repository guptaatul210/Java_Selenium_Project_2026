package locators;
import constants.Endpoints;

public class PageObjects {

	public class googlesearchpage{
		public static final String googlesearchbox = Endpoints.NAME+"~"+"{}";
		public static final String gsearchbox = Endpoints.XPATH+"~"+".//*[@name = '{}']";
	}
}
