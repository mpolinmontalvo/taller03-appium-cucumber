package runner;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class MyStepdefs {

    private String horaSeleccionada;
    private String minutosSeleccionado;
    private String periodoSeleccionado;
    private String tituloAlarma;
    private AppiumDriver device;

    @Given("el usuario abre la aplicacion Reloj")
    public void elUsuarioAbreLaAplicacionReloj() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appium:deviceName","Pixel XL A14");
        capabilities.setCapability("appium:platformVersion","14.0");
        capabilities.setCapability("appium:appPackage","com.google.android.deskclock");
        capabilities.setCapability("appium:appActivity","com.android.deskclock.DeskClock");
        capabilities.setCapability("platformName","Android");
        capabilities.setCapability("appium:automationName","uiautomator2");

        device = new AppiumDriver(new URL("http://127.0.0.1:4723/"), capabilities);
        Hooks.driver = device;

        device.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
    }

    @When("el usuario crea una alarma a las {string} {string} {string}")
    public void elUsuarioCreaUnaAlarmaALas(String hora, String minutos, String periodo) {
        this.horaSeleccionada = hora;
        this.minutosSeleccionado = minutos;
        this.periodoSeleccionado = periodo;
        device.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        //clic en el icono Alarma
        device.findElement(By.xpath(
                "(//android.widget.ImageView[@resource-id='com.google.android.deskclock:id/navigation_bar_item_icon_view'])[1]"
        )).click();
        //clic en el boton "+"
        device.findElement(By.id("com.google.android.deskclock:id/fab")).click();
        //Selecionar la hora
        device.findElement(AppiumBy.accessibilityId(hora + " o'clock")).click();
        //Selecionar minutos
        device.findElement(AppiumBy.accessibilityId(minutos + " minutes")).click();
        //Selecionar PM
        String periodoId = periodo.equalsIgnoreCase("am")
                ? "com.google.android.deskclock:id/material_clock_period_am_button"
                : "com.google.android.deskclock:id/material_clock_period_pm_button";

        device.findElement(By.id(periodoId)).click();

        //Clic en el botón OK
        device.findElement(By.id("com.google.android.deskclock:id/material_timepicker_ok_button")).click();
    }

    @And("configura la repeticion para los dias {string}")
    public void configuraLaRepeticionParaLosDias(String dias) {
        //Selecionar días
        if (dias.contains("Lunes"))
            device.findElement(By.id("com.google.android.deskclock:id/day_button_1")).click();
        if (dias.contains("Martes"))
            device.findElement(By.id("com.google.android.deskclock:id/day_button_2")).click();
        if (dias.contains("Miércoles"))
            device.findElement(By.id("com.google.android.deskclock:id/day_button_3")).click();
        if (dias.contains("Jueves"))
            device.findElement(By.id("com.google.android.deskclock:id/day_button_4")).click();
        if (dias.contains("Viernes"))
            device.findElement(By.id("com.google.android.deskclock:id/day_button_5")).click();
        if (dias.contains("Sabado"))
            device.findElement(By.id("com.google.android.deskclock:id/day_button_6")).click();
        if (dias.contains("Domingo"))
            device.findElement(By.id("com.google.android.deskclock:id/day_button_7")).click();
    }

    @And("nombra la etiqueta {string}")
    public void nombraLaEtiqueta(String titulo) {
        this.tituloAlarma = titulo;

        //clic en Label
        device.findElement(By.id("com.google.android.deskclock:id/edit_label")).click();
        device.findElement(By.id("com.google.android.deskclock:id/label_input_field")).sendKeys(titulo);
        //clic en ok
        device.findElement(By.id("android:id/button1")).click();
    }

    @And("guarda la alarma")
    public void guardaLaAlarma() {
        //Minimizar alarma
        device.findElement(By.id("com.google.android.deskclock:id/arrow")).click();
    }

    @Then("la alarma aparece en la lista de alarmas")
    public void laAlarmaApareceEnLaListaDeAlarmas() {

        WebDriverWait wait = new WebDriverWait(device, Duration.ofSeconds(5));

        String horaEsperada = horaSeleccionada + ":" + minutosSeleccionado;

        By horaAlarma = By.xpath(
                "//android.widget.TextView[@resource-id='com.google.android.deskclock:id/digital_clock' " +
                        "and contains(@text,'" + horaEsperada + "')]"
        );

        Assertions.assertDoesNotThrow(() ->
                wait.until(ExpectedConditions.visibilityOfElementLocated(horaAlarma))
        );
    }

}
