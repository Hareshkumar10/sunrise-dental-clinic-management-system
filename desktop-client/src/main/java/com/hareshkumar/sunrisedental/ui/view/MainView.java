package com.hareshkumar.sunrisedental.ui.view;

import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.Unit;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Welcome | Sunrise Dental Clinic")
public class MainView extends VerticalLayout {
    public MainView() {
        setSizeFull();
        setPadding(true);
        setSpacing(true);
        setAlignItems(FlexComponent.Alignment.CENTER);
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        getStyle()
                .set("background", "linear-gradient(145deg, var(--lumo-contrast-5pct), var(--lumo-primary-color-10pct))")
                .set("min-height", "100vh");

        VerticalLayout panel = new VerticalLayout();
        panel.setWidthFull();
        panel.setMaxWidth(760, Unit.PIXELS);
        panel.setPadding(true);
        panel.setSpacing(true);
        panel.setAlignItems(FlexComponent.Alignment.CENTER);
        panel.getStyle()
                .set("background", "var(--lumo-base-color)")
                .set("border", "1px solid var(--lumo-contrast-10pct)")
                .set("border-radius", "var(--lumo-border-radius-l)")
                .set("box-shadow", "var(--lumo-box-shadow-m)");

        Icon logo = VaadinIcon.USER_HEART.create();
        logo.setSize("52px");
        logo.setColor("var(--lumo-primary-color)");

        H1 heading = new H1("Welcome");
        heading.getStyle().set("margin", "0");
        Paragraph introduction = new Paragraph(
                "Securely manage appointments, profiles, treatment information and billing from any supported device.");
        introduction.getStyle().set("text-align", "center").set("max-width", "560px");

        Button signIn = new Button("Sign in", VaadinIcon.SIGN_IN.create());
        signIn.getElement().getThemeList().add("primary");
        Button createAccount = new Button("Create account", VaadinIcon.USER_CARD.create());
        HorizontalLayout actions = new HorizontalLayout(signIn, createAccount);
        actions.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        actions.getStyle().set("flex-wrap", "wrap");

        Paragraph accessibility = new Paragraph(new Text("Responsive Java interface with keyboard-accessible controls."));
        accessibility.getStyle().set("color", "var(--lumo-secondary-text-color)").set("font-size", "var(--lumo-font-size-s)");

        panel.add(logo, heading, introduction, actions, accessibility);
        add(panel);
    }
}
