package page;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

public class InventoryPage extends PageObject {
    @FindBy(className = "title")
    WebElementFacade titulo;

    @FindBy(className = "app_logo")
    WebElementFacade logo;

    @FindBy(id = "react-burger-menu-btn")
    WebElementFacade btnMenu;

    public boolean paginaInventarioVisible() {
        return titulo.isDisplayed();
    }

    public boolean logoVisible() {
        return logo.isDisplayed();
    }

    public boolean botonMenuVisible() {
        return btnMenu.isDisplayed();
    }
}
