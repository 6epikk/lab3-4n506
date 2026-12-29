package expedition;

import characters.Explorer;
import characters.Restable;
import exceptions.ExhaustedException;
import expedition.route.Place;
import expedition.route.Stage;
import world.Plane;
import world.Weather;

import java.util.ArrayList;
import java.util.Random;

public class Expedition {
    private final ArrayList<Explorer> team=new ArrayList<>();
    private final ArrayList<Stage> route=new ArrayList<>();
    private final Weather weather;
    private final Plane plane;
    private final Random random;
    private int elapsedMinutes;

    public Expedition(Random random) {
        this.random=random;
        weather=new Weather(-10-random.nextInt(21), random.nextBoolean());
        plane=new Plane(weather);

        // Пункт назначения, минуты, сложность, расстояние до самолёта.
        route.add(new Stage(Place.SLOPE, 3, 4, 900));
        route.add(new Stage(Place.MAZE, 4, 5, 650));
        route.add(new Stage(Place.TERRACE, 5, 6, 400));
        route.add(new Stage(Place.HALFWAY, 2, 3, 200));
    }

    private void addExplorer(String name) {
        int energy=20+random.nextInt(26);
        int weight=5+random.nextInt(10);
        Explorer explorer=new Explorer(name, energy, weight);
        team.add(explorer);
        System.out.println(explorer+", рюкзак "+weight+" кг.");
    }

    public void run() {
        System.out.println("На вершине башни. "+weather+".");
        addExplorer("Иван");
        addExplorer("Павел");
        for (Explorer explorer:team) {
            explorer.prepare(weather.getTemperature());
        }
        System.out.println("Мы опустили рюкзаки, застегнули куртки и снова надели рюкзаки.");

        for (Stage stage:route) {
            travel(stage);
            checkVisibility(stage.distanceToPlane());
        }
        lookAtCity();
    }

    private int cost(Explorer explorer, Stage stage) {
        return stage.difficulty()+explorer.extraCost(weather.getTemperature());
    }

    private void travel(Stage stage) {
        while (true) {
            try {
                // Проверяем всю группу до первого перемещения.
                for (Explorer explorer:team) {
                    explorer.checkEnergy(cost(explorer, stage));
                }
                for (Explorer explorer:team) {
                    explorer.moveTo(stage.target(), cost(explorer, stage));
                }
                break;
            } catch (ExhaustedException e) {
                System.out.println(e.getMessage());
                System.out.println("Мы остановились на минуту, чтобы перевести дух.");
                restTogether();
            }
        }

        elapsedMinutes+=stage.minutes();
        String action=switch (stage.target()) {
            case SLOPE->"Мы спустились по замёрзшей каменной осыпи.";
            case MAZE->"Мы молча прошли через лабиринт древних руин.";
            case TERRACE->"По крутой террасе мы вышли к подножию гор.";
            case HALFWAY->"Мы на полпути от террасы к самолёту.";
            case AIRFIELD->"Мы добрались до самолёта.";
            case TOWER->"Мы на вершине башни.";
        };
        System.out.println(elapsedMinutes+" мин. "+action);
        System.out.println("Силы группы: "+team);
    }

    private void restTogether() {
        for (Restable member:team) {
            member.rest(15);
        }
        elapsedMinutes++;
    }

    private void checkVisibility(int distance) {
        boolean wasVisible=plane.isVisible();
        boolean visible=plane.updateVisibility(distance);
        if (visible&&!wasVisible) {
            System.out.println("В "+distance+" м среди руин показался силуэт самолёта.");
        } else if (!visible&&weather.hasFog()&&distance==400) {
            System.out.println("Туман пока скрывает самолёт.");
        }
    }

    private void lookAtCity() {
        restTogether();
        for (Explorer explorer:team) {
            explorer.lookBack();
        }
        System.out.println("После минуты отдыха: "+team);
        System.out.println("Мы оглянулись на покинутый город.");
        boolean wasFoggy=weather.hasFog();
        weather.change(random);
        if (weather.hasFog()) {
            System.out.println("За дымкой едва видны башни покинутого города.");
        } else if (wasFoggy) {
            System.out.println("Дымка рассеялась. На фоне неба проступили каменные джунгли.");
        } else {
            System.out.println("На фоне неба чётко видны башни древнего города.");
        }
        if (weather.dustRises()) {
            System.out.println("Ветер поднял снежную пыль, и в небе сложился странный узор.");
        } else {
            System.out.println("Ветер стих. Снежная пыль осела на камни.");
        }
    }
}
