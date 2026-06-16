import os
import pandas as pd
from selenium import webdriver
from selenium.webdriver.chrome.options import Options
from webdriver_manager.chrome import ChromeDriverManager
from selenium.webdriver.chrome.service import Service

def run_tests():
    print("Starting E2E Selenium Tests for Detox...")
    
    # Configure Headless Chrome
    chrome_options = Options()
    chrome_options.add_argument("--headless")
    chrome_options.add_argument("--no-sandbox")
    chrome_options.add_argument("--disable-dev-shm-usage")
    
    service = Service(ChromeDriverManager().install())
    driver = webdriver.Chrome(service=service, options=chrome_options)
    
    test_results = []
    
    try:
        # Test Navigation to Detox Repo
        url = "https://github.com/bharathnow/Detox"
        print(f"Navigating to {url}...")
        driver.get(url)
        title = driver.title
        print(f"Page title: {title}")
        
        test_results.append({
            "Test Case": "Navigate to Detox Repository",
            "Status": "PASSED",
            "Details": f"Successfully loaded page. Title: {title}"
        })
    except Exception as e:
        print(f"Error during E2E navigation test: {e}")
        test_results.append({
            "Test Case": "Navigate to Detox Repository",
            "Status": "FAILED",
            "Details": str(e)
        })
    finally:
        driver.quit()
        
    # Save test results to the excel file expected by the GitHub Actions artifact upload step
    output_file = "E2E_Test_Report_Detox.xlsx"
    df = pd.DataFrame(test_results)
    df.to_excel(output_file, index=False)
    print(f"E2E Tests Completed. Report generated: {output_file}")

if __name__ == "__main__":
    run_tests()
