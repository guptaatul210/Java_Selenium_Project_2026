package utils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.List;

public class Library {
	
	 
		 /**
	     * Click on a web Element
	     */
	    public static void click(WebDriver driver, WebElement element) {
	    	try {
	    		element.click();
	    	}catch(Exception e) {
	    		try {
	    		JavascriptExecutor js = (JavascriptExecutor) driver;
	    		js.executeScript("arguments[0].scrollIntoView(true);", element);
	            js.executeScript("arguments[0].click();", element);
	    		}
	    		catch(Exception e2) {
	    			Actions actions = new Actions(driver);
	    	        actions.moveToElement(element).click().build().perform();
	    		}
	    	}
	    }
	    	
		 /**
	     * Click on a web Element for Vulnerable point where Stale Element Exception can appear 
	     */
	    	public static void safeClick(WebDriver driver, String objectdesc, String text) throws Exception {
	    		WebElement element = null;
	    	    if(text == null ) {
	    	    	element = Library.getObjectnew(driver, objectdesc);
	    	    	Library.click(driver, element);
	    	    	}
	    	    else {
	    	    	element = Library.getObject(driver, objectdesc, text);
	    	    	Library.click(driver, element);
	    	    }
	    	    }
		    	
	    	/**
		     * Right Click on a web Element
		     */	
	    	public static void rightClick(WebDriver driver, WebElement element) {
	    	    if (driver == null || element == null) {
	    	        throw new IllegalArgumentException("Driver or Element is null");
	    	    }

	    	    boolean clicked = false;

	    	    // 1️⃣ Try Actions right-click
	    	    try {
	    	        Actions actions = new Actions(driver);
	    	        actions.moveToElement(element)
	    	               .pause(200)
	    	               .contextClick()
	    	               .build()
	    	               .perform();
	    	        clicked = true;
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback to JavaScript ONLY if not clicked
	    	    if (!clicked) {
	    	        try {
	    	            JavascriptExecutor js = (JavascriptExecutor) driver;
	    	            js.executeScript(
	    	                "var evt = new MouseEvent('contextmenu', {bubbles:true, cancelable:true});"
	    	                + "arguments[0].dispatchEvent(evt);",
	    	                element
	    	            );
	    	            clicked = true;
	    	        } catch (Exception e) {
	    	            throw new RuntimeException("Unable to perform right click on element", e);
	    	        }
	    	    }
	    	}

	    	/**
		     * Get Text from a web Element
		     */	
	    	public static String getText(WebDriver driver, WebElement element) {
	    	    if (driver == null || element == null) {
	    	        throw new IllegalArgumentException("Driver or Element is null");
	    	    }

	    	    String text = null;

	    	    // 1️⃣ Try normal getText()
	    	    try {
	    	        text = element.getText();
	    	        if (text != null && !text.trim().isEmpty()) {
	    	            return text.trim();
	    	        }
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback to JavaScript
	    	    try {
	    	        JavascriptExecutor js = (JavascriptExecutor) driver;
	    	        text = (String) js.executeScript(
	    	                "return arguments[0].innerText || arguments[0].textContent;",
	    	                element
	    	        );
	    	        if (text != null) {
	    	            return text.trim();
	    	        }
	    	    } catch (Exception e) {
	    	        throw new RuntimeException("Unable to get text from element", e);
	    	    }

	    	    return "";
	    	}

	    	/**
		     * Get Link from a web Element, and xpath should be upto anchor tag a
		     */	
	    	public static String getLink(WebDriver driver, WebElement element) {
	    	    if (driver == null || element == null) {
	    	        throw new IllegalArgumentException("Driver or Element is null");
	    	    }

	    	    String link = null;

	    	    // 1️⃣ Try normal Selenium getAttribute
	    	    try {
	    	        link = element.getAttribute("href");
	    	        if (link != null && !link.trim().isEmpty()) {
	    	            return link.trim();
	    	        }
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback to JavaScript
	    	    try {
	    	        JavascriptExecutor js = (JavascriptExecutor) driver;
	    	        link = (String) js.executeScript(
	    	                "return arguments[0].href || arguments[0].getAttribute('href');",
	    	                element
	    	        );

	    	        if (link != null) {
	    	            return link.trim();
	    	        }
	    	    } catch (Exception e) {
	    	        throw new RuntimeException("Unable to get link (href) from element", e);
	    	    }

	    	    return "";
	    	}

	    	/**
		     * Enter Text from a web Element
		     */	
	    	public static void enterText(WebDriver driver, WebElement element, String text) {
	    	    if (driver == null || element == null) {
	    	        throw new IllegalArgumentException("Driver or Element is null");
	    	    }

	    	    if (text == null) {
	    	        throw new IllegalArgumentException("Text to enter cannot be null");
	    	    }

	    	    boolean entered = false;
                text =  text.trim();
	    	    // 1️⃣ Try normal sendKeys
	    	    try {
	    	        element.clear();
	    	        element.sendKeys(text);
	    	        entered = true;
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback to Actions ONLY if not entered
	    	    if (!entered) {
	    	        try {
	    	            Actions actions = new Actions(driver);
	    	            actions.moveToElement(element)
	    	                   .click()
	    	                   .sendKeys(text)
	    	                   .build()
	    	                   .perform();
	    	            entered = true;
	    	        } catch (Exception e) {
	    	            // ignore and try next
	    	        }
	    	    }

	    	    // 3️⃣ Final fallback to JavaScript
	    	    if (!entered) {
	    	        try {
	    	            JavascriptExecutor js = (JavascriptExecutor) driver;
	    	            js.executeScript(
	    	                "arguments[0].value=''; arguments[0].value=arguments[1];",
	    	                element, text
	    	            );
	    	        } catch (Exception e) {
	    	            throw new RuntimeException("Unable to enter text into element", e);
	    	        }
	    	    }
	    	}

	    	/**
		     * Select Value from a Drop Down using a visible text
		     */	
	    	public static void selectByVisibleText(WebDriver driver, WebElement element, String value) {
	    	    if (driver == null || element == null) {
	    	        throw new IllegalArgumentException("Driver or Element is null");
	    	    }

	    	    if (value == null) {
	    	        throw new IllegalArgumentException("Value to select cannot be null");
	    	    }

	    	    boolean selected = false;

	    	    // 1️⃣ Try Selenium Select class
	    	    try {
	    	        Select select = new Select(element);
	    	        select.selectByVisibleText(value);
	    	        selected = true;
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback to JavaScript (for select tag)
	    	    if (!selected) {
	    	        try {
	    	            JavascriptExecutor js = (JavascriptExecutor) driver;
	    	            js.executeScript(
	    	                "var select = arguments[0];" +
	    	                "for (var i = 0; i < select.options.length; i++) {" +
	    	                "  if (select.options[i].text.trim() === arguments[1]) {" +
	    	                "    select.selectedIndex = i;" +
	    	                "    select.dispatchEvent(new Event('change'));" +
	    	                "    break;" +
	    	                "  }" +
	    	                "}",
	    	                element, value
	    	            );
	    	            selected = true;
	    	        } catch (Exception e) {
	    	            // ignore and try next
	    	        }
	    	    }

	    	    // 3️⃣ Final fallback using Actions (custom dropdowns)
	    	    if (!selected) {
	    	        try {
	    	            Actions actions = new Actions(driver);
	    	            actions.moveToElement(element).click().sendKeys(value).sendKeys(Keys.ENTER).build().perform();
	    	        } catch (Exception e) {
	    	            throw new RuntimeException("Unable to select value from list box", e);
	    	        }
	    	    }
	    	}

	    	/**
		     * Select Value from a Drop Down using an Index
		     */	
	    	public static void selectByIndex(WebDriver driver, WebElement element, int index) {
	    	    if (driver == null || element == null) {
	    	        throw new IllegalArgumentException("Driver or Element is null");
	    	    }

	    	    if (index < 0) {
	    	        throw new IllegalArgumentException("Index cannot be negative");
	    	    }

	    	    boolean selected = false;

	    	    // 1️⃣ Try Selenium Select class
	    	    try {
	    	        Select select = new Select(element);
	    	        select.selectByIndex(index);
	    	        selected = true;
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback to JavaScript (for <select> elements)
	    	    if (!selected) {
	    	        try {
	    	            JavascriptExecutor js = (JavascriptExecutor) driver;
	    	            js.executeScript(
	    	                "var select = arguments[0];" +
	    	                "if (select.options.length > arguments[1]) {" +
	    	                "  select.selectedIndex = arguments[1];" +
	    	                "  select.dispatchEvent(new Event('change'));" +
	    	                "}",
	    	                element, index
	    	            );
	    	            selected = true;
	    	        } catch (Exception e) {
	    	            // ignore and try next
	    	        }
	    	    }

	    	    // 3️⃣ Fallback using Actions (for custom dropdowns)
	    	    if (!selected) {
	    	        try {
	    	            Actions actions = new Actions(driver);
	    	            actions.moveToElement(element)
	    	                   .click()
	    	                   .sendKeys(Keys.ARROW_DOWN) // repeat index times
	    	                   .pause(200)
	    	                   .sendKeys(Keys.ENTER)
	    	                   .build()
	    	                   .perform();
	    	        } catch (Exception e) {
	    	            throw new RuntimeException("Unable to select index from list box", e);
	    	        }
	    	    }
	    	}

	    	/**
		     * This method will perform Drag and Drop Operation
		     */	
	    	public static void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
	    	    if (driver == null || source == null || target == null) {
	    	        throw new IllegalArgumentException("Driver, source, or target element is null");
	    	    }

	    	    boolean done = false;

	    	    // 1️⃣ Try Selenium Actions dragAndDrop
	    	    try {
	    	        Actions actions = new Actions(driver);
	    	        actions.dragAndDrop(source, target).build().perform();
	    	        done = true;
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback: clickAndHold + moveToElement + release
	    	    if (!done) {
	    	        try {
	    	            Actions actions = new Actions(driver);
	    	            actions.clickAndHold(source)
	    	                   .pause(200)
	    	                   .moveToElement(target)
	    	                   .pause(200)
	    	                   .release()
	    	                   .build()
	    	                   .perform();
	    	            done = true;
	    	        } catch (Exception e) {
	    	            // ignore and try fallback
	    	        }
	    	    }

	    	    // 3️⃣ Final fallback: JavaScript drag and drop
	    	    if (!done) {
	    	        try {
	    	            String script = "function simulateDragDrop(sourceNode, destinationNode) {"
	    	                    + "var EVENT_TYPES = { DRAG_END: 'dragend', DRAG_START: 'dragstart', DROP: 'drop' };"
	    	                    + "function createCustomEvent(type) {"
	    	                    + "var event = new CustomEvent('CustomEvent');"
	    	                    + "event.initCustomEvent(type, true, true, null);"
	    	                    + "event.dataTransfer = { data: {}, setData: function(key, value) { this.data[key] = value; }, getData: function(key) { return this.data[key]; } };"
	    	                    + "return event;"
	    	                    + "}"
	    	                    + "function dispatchEvent(node, type, event) {"
	    	                    + "if (node.dispatchEvent) { return node.dispatchEvent(event); }"
	    	                    + "if (node.fireEvent) { return node.fireEvent('on' + type, event); }"
	    	                    + "}"
	    	                    + "var dragStartEvent = createCustomEvent(EVENT_TYPES.DRAG_START);"
	    	                    + "dispatchEvent(sourceNode, EVENT_TYPES.DRAG_START, dragStartEvent);"
	    	                    + "var dropEvent = createCustomEvent(EVENT_TYPES.DROP);"
	    	                    + "dropEvent.dataTransfer = dragStartEvent.dataTransfer;"
	    	                    + "dispatchEvent(destinationNode, EVENT_TYPES.DROP, dropEvent);"
	    	                    + "var dragEndEvent = createCustomEvent(EVENT_TYPES.DRAG_END);"
	    	                    + "dragEndEvent.dataTransfer = dragStartEvent.dataTransfer;"
	    	                    + "dispatchEvent(sourceNode, EVENT_TYPES.DRAG_END, dragEndEvent);"
	    	                    + "}"
	    	                    + "simulateDragDrop(arguments[0], arguments[1]);";

	    	            JavascriptExecutor js = (JavascriptExecutor) driver;
	    	            js.executeScript(script, source, target);
	    	        } catch (Exception e) {
	    	            throw new RuntimeException("Unable to perform drag and drop", e);
	    	        }
	    	    }
	    	}

	    	/**
		     * This method will Scroll upto a WebElement
		     */	
	    	public static void scrollToElement(WebDriver driver, WebElement element) {
	    	    if (driver == null || element == null) {
	    	        throw new IllegalArgumentException("Driver or Element is null");
	    	    }

	    	    boolean scrolled = false;

	    	    // 1️⃣ Try JavaScript scrollIntoView
	    	    try {
	    	        JavascriptExecutor js = (JavascriptExecutor) driver;
	    	        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
	    	        scrolled = true;
	    	    } catch (Exception e) {
	    	        // ignore and try fallback
	    	    }

	    	    // 2️⃣ Fallback: Actions moveToElement
	    	    if (!scrolled) {
	    	        try {
	    	            Actions actions = new Actions(driver);
	    	            actions.moveToElement(element).build().perform();
	    	            scrolled = true;
	    	        } catch (Exception e) {
	    	            throw new RuntimeException("Unable to scroll to the element", e);
	    	        }
	    	    }
	    	}

	    	/**
	         * Press ENTER on the active page on a WebElement
	         */
	    	public static void pressEnter(WebDriver driver, WebElement element) {
	            if (driver == null || element == null) {
	                throw new IllegalArgumentException("Driver or Element is null");
	            }

	            boolean pressed = false;

	            // 1️⃣ Try sendKeys on element
	            try {
	                element.sendKeys(Keys.ENTER);
	                pressed = true;
	            } catch (Exception e) {
	                // ignore and try fallback
	            }

	            // 2️⃣ Fallback: Actions class
	            if (!pressed) {
	                try {
	                    Actions actions = new Actions(driver);
	                    actions.moveToElement(element)
	                           .sendKeys(Keys.ENTER)
	                           .build()
	                           .perform();
	                    pressed = true;
	                } catch (Exception e) {
	                    throw new RuntimeException("Unable to press ENTER on element", e);
	                }
	            }
	        }
	    	
	    	 /**
	         * Press ENTER on the active page (no element)
	         */
	        public static void pressSimpleEnter(WebDriver driver) {
	            if (driver == null) {
	                throw new IllegalArgumentException("Driver is null");
	            }

	            try {
	                Actions actions = new Actions(driver);
	                actions.sendKeys(Keys.ENTER).build().perform();
	            } catch (Exception e) {
	                throw new RuntimeException("Unable to press ENTER on page", e);
	            }
	        }
	    
	        /**
	         * This method will wait until Element is clickable
	         */
      

	            public static void waitUntilClickable(WebDriver driver, WebElement element) {
	                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	                JavascriptExecutor js = (JavascriptExecutor) driver;

	                try {
	                    // 🔹 Selenium based waits
	                    wait.until(ExpectedConditions.elementToBeClickable(element));
	                    wait.until(ExpectedConditions.visibilityOf(element));
	                    wait.until(d -> element.isEnabled());

	                } catch (Exception e) {

	                    try {
	                        // 🔹 JavaScript based fallback waits

	                        // Scroll into view
	                        js.executeScript(
	                                "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	                                element
	                        );

	                        // Wait until element is clickable via JS
	                        wait.until(d -> (Boolean) js.executeScript(
	                                "var elem = arguments[0];" +
	                                "return elem &&" +
	                                "elem.offsetParent !== null &&" +
	                                "!elem.disabled &&" +
	                                "window.getComputedStyle(elem).visibility !== 'hidden' &&" +
	                                "window.getComputedStyle(elem).display !== 'none';",
	                                element
	                        ));

	                    } catch (Exception jsException) {
	                        throw new TimeoutException(
	                                "Element not clickable using Selenium or JavaScript",
	                                jsException
	                        );
	                    }
	                }
	            }
	        
	            /**
		         * This method will verify that an Element should have a text
		         */
	            public static void waitUntilTextPresent(
	                    WebDriver driver,
	                    WebElement element,
	                    String expectedText) {

	                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	                JavascriptExecutor js = (JavascriptExecutor) driver;

	                try {
	                    // 🔹 Selenium-based wait
	                    wait.until(ExpectedConditions.visibilityOf(element));
	                    wait.until(ExpectedConditions.textToBePresentInElement(element, expectedText));

	                } catch (Exception e) {

	                    try {
	                        // 🔹 JavaScript-based fallback

	                        // Scroll into view
	                        js.executeScript(
	                                "arguments[0].scrollIntoView({block:'center', inline:'center'});",
	                                element
	                        );

	                        // Wait until text is present using JS
	                        wait.until(d -> {
	                            String actualText = (String) js.executeScript(
	                                    "return arguments[0].innerText || arguments[0].textContent;",
	                                    element
	                            );
	                            return actualText != null && actualText.contains(expectedText);
	                        });

	                    } catch (Exception jsException) {
	                        throw new TimeoutException(
	                                "Expected text '" + expectedText + "' not found in element",
	                                jsException
	                        );
	                    }
	                }
	            }
	        
            /**
	         * This method will wait for given seconds
	         */
        public static void waitForSeconds(WebDriver driver, int seconds) {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));

            // Wait until time expires
            wait.until(d -> true);
        }       
        
        
        public enum ScrollDirection {
            LEFT,
            RIGHT
        }
        
        /**
         * This method will Scroll to left or right as per given, from a webElement
         */
        
        public static void horizontalScroll(
                WebDriver driver,
                WebElement element,
                ScrollDirection direction) {

            JavascriptExecutor js = (JavascriptExecutor) driver;

            try {
                // Scroll element into view first
                js.executeScript(
                        "arguments[0].scrollIntoView({block:'center', inline:'nearest'});",
                        element
                );

                int scrollAmount = (direction == ScrollDirection.RIGHT) ? 300 : -300;

                // Horizontal scroll from the given element
                js.executeScript(
                        "arguments[0].scrollLeft = arguments[0].scrollLeft + arguments[1];",
                        element,
                        scrollAmount
                );

            } catch (Exception e) {
                throw new RuntimeException(
                        "Horizontal scroll failed for direction: " + direction,
                        e
                );
            }
        }

	     public static String getWebElementContainsText(String locator, String text) {
	    	 locator = locator.replace("{}", text);
	    	 return locator;
	     }
	     
	     
	     
	     public static String getWebElementContainsMultipleText(String locator, String text1, String text2) {
	    	    if (locator == null) return null;

	    	    // Replace first {}
	    	    locator = locator.replaceFirst("\\{}", text1);

	    	    // Replace second {}
	    	    locator = locator.replaceFirst("\\{}", text2);

	    	    return locator;
	    	}
	     
	     
	     public static WebElement getObjectnew(WebDriver driver, String objectdesc) throws Exception
	      {
	    	  String identifier = null;
	    	  String description = null;
	    	  WebElement element = null;
	    	  By searchBy = null;
	    	  if(objectdesc.equals(null)|| objectdesc.trim().equals(""))
	    	  {
	    		  throw new Exception("Object description must be provided");
	    	  }
	    	  else
	    	  {
	    		  identifier = objectdesc.split("~")[0].trim();
	    		  String olddescription =  objectdesc.split("~")[1].trim(); 
	    		
	    		  if(identifier.equals("xpath"))
	    		  {
	    			  searchBy = By.xpath(description);
	    		  }
	    		  else if(identifier.equals("name"))
	    		  {
	    			  searchBy = By.name(description);
	    		  }
	    		  else if(identifier.equals("id"))
	    		  {
	    			  searchBy = By.id(description);
	    		  }
	    		  else if(identifier.equals("cssselector"))
	    		  {
	    			  searchBy = By.cssSelector(description);
	    		  }
	    		  else if(identifier.equals("tagname"))
	    		  {
	    			  searchBy = By.tagName(description);
	    		  }
	    		  else if(identifier.equals("linktext"))
	    		  {
	    			  searchBy = By.linkText(description);
	    		  }
	    		  else if(identifier.equals("partiallinktext"))
	    		  {
	    			  searchBy = By.partialLinkText(description);
	    		  }
	    		  else  if(identifier.equals("classname"))
	    		  {
	    			  searchBy = By.className(description);
	    		  }
	    		  else
	    		  {
	    			  throw new Exception("Object description or searchtype is invalid");
	    		  }
	    		  element = driver.findElement(searchBy);
	    	  
	    	  return element;
	      }
	      }
	     
	     public static WebElement getObject(WebDriver driver, String objectdesc, String text) throws Exception
	      {
	    	  String identifier = null;
	    	  String description = null;
	    	  WebElement element = null;
	    	  By searchBy = null;
	    	  if(objectdesc.equals(null)|| objectdesc.trim().equals(""))
	    	  {
	    		  throw new Exception("Object description must be provided");
	    	  }
	    	  else
	    	  {
	    		  identifier = objectdesc.split("~")[0].trim();
	    		  String olddescription =  objectdesc.split("~")[1].trim(); 
	    		  description = utils.Library.getWebElementContainsText(olddescription, text);
	    		  System.out.println(description);
	    		  if(identifier.equals("xpath"))
	    		  {
	    			  searchBy = By.xpath(description);
	    		  }
	    		  else if(identifier.equals("xpath"))
	    		  {
	    			  searchBy = By.xpath(description);
	    		  }
	    		  else if(identifier.equals("name"))
	    		  {
	    			  searchBy = By.name(description);
	    		  }
	    		  else if(identifier.equals("id"))
	    		  {
	    			  searchBy = By.id(description);
	    		  }
	    		  else if(identifier.equals("cssselector"))
	    		  {
	    			  searchBy = By.cssSelector(description);
	    		  }
	    		  else if(identifier.equals("tagname"))
	    		  {
	    			  searchBy = By.tagName(description);
	    		  }
	    		  else if(identifier.equals("linktext"))
	    		  {
	    			  searchBy = By.linkText(description);
	    		  }
	    		  else if(identifier.equals("partiallinktext"))
	    		  {
	    			  searchBy = By.partialLinkText(description);
	    		  }
	    		  else  if(identifier.equals("classname"))
	    		  {
	    			  searchBy = By.className(description);
	    		  }
	    		  else
	    		  {
	    			  throw new Exception("Object description or searchtype is invalid");
	    		  }
	    		  element = driver.findElement(searchBy);
	    	  }
	    	  return element;
	      }
	      
	      public static List<WebElement> getObjects(WebDriver driver, String objectdesc, String text1, String text2) throws Exception
	      {
	    	  List<WebElement> list = null;
	    	  String identifier = null;
	    	  String description = null;
	    	  WebElement element = null;
	    	  By searchBy = null;
	    	  if(objectdesc.equals(null)|| objectdesc.trim().equals(""))
	    	  {
	    		  throw new Exception("Object description must be provided");
	    	  }
	    	  else
	    	  {
	    		  identifier = objectdesc.split("~")[0].trim();
	    		  String olddescription =  objectdesc.split("~")[1].trim(); 
	    		  description = utils.Library.getWebElementContainsMultipleText(olddescription, text1, text2);
	    		  if(identifier.equals("xpath"))
	    		  {
	    			  searchBy = By.xpath(description);
	    		  }
	    		  else if(identifier.equals("xpath"))
	    		  {
	    			  searchBy = By.xpath(description);
	    		  }
	    		  else if(identifier.equals("name"))
	    		  {
	    			  searchBy = By.name(description);
	    		  }
	    		  else if(identifier.equals("id"))
	    		  {
	    			  searchBy = By.id(description);
	    		  }
	    		  else if(identifier.equals("cssselector"))
	    		  {
	    			  searchBy = By.cssSelector(description);
	    		  }
	    		  else if(identifier.equals("tagname"))
	    		  {
	    			  searchBy = By.tagName(description);
	    		  }
	    		  else if(identifier.equals("linktext"))
	    		  {
	    			  searchBy = By.linkText(description);
	    		  }
	    		  else if(identifier.equals("partiallinktext"))
	    		  {
	    			  searchBy = By.partialLinkText(description);
	    		  }
	    		  else  if(identifier.equals("classname"))
	    		  {
	    			  searchBy = By.className(description);
	    		  }
	    		  else
	    		  {
	    			  throw new Exception("Object description or searchtype is invalid");
	    		  }
	    		  list = driver.findElements(searchBy);
	    	  }
	    	  return list;
	      }
	      
	      
}
