import { useParams } from "react-router-dom";
import ReactPlayer from "react-player";
import "./Trailer.css";
import React from "react";

const Trailer = () => {
  let params = useParams();
  const key = params.ytTrailerId;
  console.log("Trailer key:", key);

  return (
    <div className="react-player-container">
      {key != null ? (
        <ReactPlayer
          controls={true}
          playing={true}
          muted={true}
          src={`https://www.youtube.com/watch?v=${key}`}
          width="100%"
          height="100%"
          config={{
            youtube: {
              playerVars: {
                autoplay: 1,
                mute: 1,
                origin: window.location.origin,
              },
            },
          }}
        />
      ) : null}
    </div>
  );
};

export default Trailer;
