package pages;

import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

// Encapsulation: keeping data(locator) private and accessing those through methods
public class DownloadUpload {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Elements")).click();
      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Upload and Download")).click();
    Download download = page.waitForDownload(() -> {
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Download")).click();
    });
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose File")).click();
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Choose File")).setInputFiles(Paths.get("debug.log"));
    ssh-keygen -t ed25519 -C "automation.psny@gmail.com"}

