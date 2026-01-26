package com.goneworlds.core.daemon.heroes.blaze;

import com.goneworlds.core.daemon.passive.Passive;
import com.goneworlds.core.daemon.passive.Passives;
import com.goneworlds.core.daemon.passive.applier.HealthPassiveApplier;
import com.goneworlds.core.daemon.passive.applier.SpeedPassiveApplier;
import com.google.inject.Provider;

import java.util.List;

public class BlazePassivesProvider implements Provider<Passives> {

    @Override
    public Passives get() {
        return new Passives(List.of(
                new Passive(
                        "amir_health_passive",
                        "Increases Amir's health by 3 points.",
                        "Health Boost",
                        new HealthPassiveApplier(3)
                ),
                new Passive(
                        "amir_speed_passive",
                        "Increases Amir's movement speed by 1.1 points.",
                        "Speed Boost",
                        new SpeedPassiveApplier(1.1f)
                )
        ));
    }
}
