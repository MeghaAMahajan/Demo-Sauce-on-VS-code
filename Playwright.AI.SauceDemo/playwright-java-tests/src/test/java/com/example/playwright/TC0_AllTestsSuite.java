package com.example.playwright;

import org.junit.platform.suite.api.IncludeClassNamePatterns;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectPackages("com.example.playwright")
@IncludeClassNamePatterns({"^TC0.*"})
public class TC0_AllTestsSuite {
}
