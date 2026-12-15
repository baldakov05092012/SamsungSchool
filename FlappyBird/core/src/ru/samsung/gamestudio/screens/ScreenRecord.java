
package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Preferences;

import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.TextButton;
import ru.samsung.gamestudio.components.PointCounter;

public class ScreenRecord implements Screen {

    MyGdxGame myGdxGame;

    MovingBackground background;
    TextButton buttonBack;
    PointCounter pointCounter;

    Preferences preferences;
    TextButton buttonReset;

    public ScreenRecord(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        background = new MovingBackground(
                "backgrounds/restart_bg.png"
        );

        buttonBack = new TextButton(100, 200, "Back");
        pointCounter = new PointCounter(250, 500);
        buttonReset = new TextButton(700, 200, "Reset");
        preferences = Gdx.app.getPreferences("MyGameSettings");
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {

            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(
                            Gdx.input.getX(),
                            Gdx.input.getY(),
                            0
                    )
            );

            if (buttonBack.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            } else if (buttonReset.isHit((int) touch.x, (int) touch.y)) {
                preferences.putInteger("bestScore", 0);
                preferences.flush();
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(
                myGdxGame.camera.combined
        );

        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        buttonBack.draw(myGdxGame.batch);
        buttonReset.draw(myGdxGame.batch);
        int bestScore = preferences.getInteger("bestScore", 0);

        pointCounter.draw(myGdxGame.batch, bestScore);

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        background.dispose();
        buttonBack.dispose();
        pointCounter.dispose();
        buttonReset.dispose();
    }
}

