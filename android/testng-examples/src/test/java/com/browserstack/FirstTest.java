package com.browserstack;

import java.time.Duration;
import java.util.Random;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class FirstTest extends AppiumTest {
	
	@Test
	public void test() {
		try {
			FirstTest.setCapabilities(new DesiredCapabilities());
		} catch (Exception e) {
			e.printStackTrace();
			driver.quit();
		}
		try {
			FirstTest.doCodeLogin(driver);
		} catch (Exception e) {
			e.printStackTrace();
			driver.quit();
		}
		if(new Random().nextInt(1) < 1) {
			try {
				FirstTest.doAddPost(driver);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(new Random().nextInt(1) < 1) {
			try {
				FirstTest.doLikePost(driver);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(new Random().nextInt(1) < 1) {
			try {
				FirstTest.doAddCourse(driver);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(new Random().nextInt(1) < 1) {
			try {
				FirstTest.doAddComment(driver);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(new Random().nextInt(1) < 1) {
			try {
				FirstTest.doJournalEntry(driver);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(new Random().nextInt(1) < 1) {
			try {
				FirstTest.changeSettings(driver);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		if(new Random().nextInt(1) < 1) {
			try {
				FirstTest.checkSosResources(driver);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	private static void setCapabilities(DesiredCapabilities capabilities) throws Exception {
		capabilities.setCapability("browserstack.appiumLogs", "true");
		capabilities.setCapability("browserstack.video", "true");
		capabilities.setCapability("browserstack.console", "info");
	}

	private static void doCodeLogin(AppiumDriver driver) throws Exception {
		FirstTest.doSendKeys(driver, AppiumTest.CodeField, "333");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.CodeButton);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.PasswordField, "sstancavage@theguideapp.com");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.PasswordField, "Goku2gokU");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.SubmitButton);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.WelcomeButton);
		Thread.sleep(AppiumTest.ShortSleep);
	}

	private static void doAddPost(AppiumDriver driver) throws Exception {
		FirstTest.doClick(driver, AppiumTest.GroupTab);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.NextButton1);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.NextButton2);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.NextButton3);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.NextButton4);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.PostButton);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.PostField, AppiumTest.loremIpsum);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.PostSubmit);
		Thread.sleep(AppiumTest.ShortSleep);
	}

	private static void doLikePost(AppiumDriver driver) throws Exception {
		FirstTest.doClick(driver, AppiumTest.GroupTab);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.LikeButton);
		Thread.sleep(AppiumTest.ShortSleep);
	}

	private static void doAddComment(AppiumDriver driver) throws Exception {
		FirstTest.doClick(driver, AppiumTest.GroupTab);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.CommentButton);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.CommentField, "@");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.MentionField);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.CommentField, " ");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.LinkButton);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.TitleField, "GUIDE");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.UrlField, "https://www.theguideapp.com");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.LinkSubmit);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.CommentField, " ");
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.CommentField, AppiumTest.loremIpsum);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.CommentSubmit);
		Thread.sleep(AppiumTest.ShortSleep);
	}

	private static void doAddCourse(AppiumDriver driver) throws Exception {
		FirstTest.doClick(driver, AppiumTest.CoursesTab);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.CourseCard);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.CourseButton);
		Thread.sleep(AppiumTest.ShortSleep);
	}

	private static void doJournalEntry(AppiumDriver driver) throws Exception {
		FirstTest.doClick(driver, AppiumTest.JournalTab);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.JournalButton);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doSendKeys(driver, AppiumTest.JournalField, AppiumTest.loremIpsum);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.JournalSubmit);
		Thread.sleep(AppiumTest.ShortSleep);
	}
	
	private static void changeSettings(AppiumDriver driver) throws Exception {
		FirstTest.doClick(driver, AppiumTest.ProfileTab);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.SettingsIcon);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.PushNoteIcon);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.PushNoteIcon);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.LikesSwitch);
		Thread.sleep(AppiumTest.ShortSleep);
	}
	
	private static void checkSosResources(AppiumDriver driver) throws Exception {
		FirstTest.doClick(driver, AppiumTest.SosIcon);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.SosItem);
		Thread.sleep(AppiumTest.ShortSleep);
		FirstTest.doClick(driver, AppiumTest.SosClose);
		Thread.sleep(AppiumTest.ShortSleep);
	}
	
	private static void doClick(AppiumDriver driver, String xpath) throws Exception {
		WebElement element = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(AppiumTest.longWait))
			.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath(xpath)));
		if(element.isDisplayed() && element.isEnabled()) {
			element.click();
		}
	}
	
	private static void doSendKeys(AppiumDriver driver, String xpath, String keys) throws Exception {
		WebElement element = (WebElement) new WebDriverWait(driver, Duration.ofSeconds(AppiumTest.longWait))
			.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath(xpath)));
		if(element.isDisplayed() && element.isEnabled()) {
			element.sendKeys(keys);
		}
	}
}
