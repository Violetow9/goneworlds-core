#!/bin/sh

# shellcheck disable=SC2046
export $(grep -v '^#' .env | xargs)

image=harbor.goneworlds.dev/goneworlds/daemon-base:$GAME_IMAGE_TAG

docker image pull $image
# Run the container and get the container ID
containerId=$(docker container run --rm -d $image)
mkdir -p ./data
# Copy /data in the container to the host
docker cp $containerId:/data/ .
# Stop the container
docker container stop $containerId